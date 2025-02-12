package dijon.zombiesMain.Shooting.Shooters;

import dijon.zombiesMain.Animation.AnimationManager;
import dijon.zombiesMain.Animation.AnimationStatus;
import dijon.zombiesMain.Data.GameManager;
import dijon.zombiesMain.Data.Status;
import dijon.zombiesMain.Entities.PointDisplay;
import dijon.zombiesMain.Shooting.Guns.Gun;
import dijon.zombiesMain.Protocol.Recoiler;
import dijon.zombiesMain.Shooting.ShootingManager;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.entity.BlockDisplay;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.HashMap;

public class ShooterRunnable extends BukkitRunnable {

    public GameManager gameManager;

    public Gun gunReference;
    public ShootingManager shootingManager;
    public Player p;
    public double firePerSecond;
    public int ticksBetweenShots;
    public double holdTimer;
    public Recoiler recoiler;
    public ZombiesMain plugin;

    int cooldownTimer = 0;

    HashMap<LivingEntity, ArrayList<Raycast>> livingEntityHitMap = new HashMap<>();

    public ShooterRunnable(ZombiesMain plugin, GameManager gamemanager, ShootingManager shootingManager, Player p, Gun gun){
        this.gameManager = gamemanager;

        this.p = p;
        this.gunReference = gun;
        this.firePerSecond = gun.getFirePerSecond() - 1;
        this.shootingManager = shootingManager;
        this.plugin = plugin;
        recoiler = new Recoiler(p, gun);

        ticksBetweenShots = (int) Math.ceil(20/firePerSecond);
        holdTimer = Math.max(ticksBetweenShots, 5);

        AnimationManager.startShootingAnimation(p, gunReference);
        start();
    }

    public void start(){ //To be overridden by extensions if custom variables need to be initialized
        runTaskTimer(plugin, 0, 1);
    }

    @Override
    public void run() {

        resetZoom();

        if(cooldownTimer <= 0){
            shoot();
        }
        cooldownTimer--;

        holdTimer--;
        if(holdTimer <= 0){
            shootingManager.cancelShooting(p.getUniqueId());
        }

        customRunnableExceptions();
    }

    public void customRunnableExceptions(){ //To Be Overridden

    }

    public void refresh(){
        if(holdTimer <= 5) holdTimer = 5;
    }

    public void shoot(){ //To be overriden
        fireBasicShot();
    }

    public void fireBasicShot(){

        if(gameManager.getPlayerDataManager().getStatus(p).equals(Status.RELOADING)) return;

        cooldownTimer = ticksBetweenShots;
        setZoom();
        if(!p.isSneaking()) muzzleParticleSpawn();

        if(gunReference.getClipAmmo() <= 0){
            p.playSound(p, Sound.ITEM_FLINTANDSTEEL_USE, 1, 0.75f);
            shootingManager.reloadAttempt(p);
            return;
        } //Check if clip is empty

        gunReference.reduceAmmo();

        livingEntityHitMap = new HashMap<>(); //Reset the living entity map

        fireAllShots();

        processMultipleLivingEntitiesShot();

        if(!(AnimationManager.getCurrentAnimationStatus(p).equals(AnimationStatus.SHOOTING) || AnimationManager.getCurrentAnimationStatus(p).equals(AnimationStatus.SCOPE_SHOOT))){
            AnimationManager.startShootingAnimation(p, gunReference);
        }
    }

    public void fireAllShots(){
        for(int i=0;i<gunReference.getRaysPerShot();i++){

            boolean bloomEnabled = !p.isSneaking();

            Raycast ray = new Raycast(p, gunReference.getMaximumRange(), 2, gunReference.getBloomAngle(), bloomEnabled, gunReference.getParticle(), gunReference.getRandomizedDust(30));

            p.getWorld().spawnParticle(gunReference.getParticle(), ray.getFinalLoc(), 5, 0, 0, 0, 0, gunReference.getRandomizedDust(30), true);
            p.getWorld().playSound(p.getLocation(), gunReference.getSound(), 10, 2);

            if(ray.getEntities() != null){
                entityShotLanded(ray, gunReference.getRaysPerShot());
                continue;
            }
            if(ray.getBlockFound() != null){
                blockShotLanded(ray);
            }
        }
    }

    //-----PROCESSING ENTITIES BEING SHOT-------

    public void entityShotLanded(Raycast ray, int raysPerShot){ //If multiple rays are fired (Shotgun) process them separately, if only one is shot, just damage the entity
        if(ray.getEntity() instanceof LivingEntity victim){
            if(raysPerShot == 1){
                processSingeLivingEntityShot(victim, ray);
            }else{
                addLivingEntityToHitList((LivingEntity) ray.getEntity(), ray);
            }
        }
        if(ray.getEntity() instanceof BlockDisplay) blockEntityShot(ray);
    }

    public void addLivingEntityToHitList(LivingEntity livingEntity, Raycast ray){
        if(livingEntityHitMap.containsKey(livingEntity)){
            livingEntityHitMap.get(livingEntity).add(ray);
        }else{
            ArrayList<Raycast> rayList = new ArrayList<>();
            rayList.add(ray);
            livingEntityHitMap.put(livingEntity, rayList);
        }
    }

    public void processMultipleLivingEntitiesShot(){ //Lets each ray act independently, then accumulates damage and applies it all at once
        if(livingEntityHitMap.isEmpty()) return;

        for(LivingEntity victim : livingEntityHitMap.keySet()){
            double totalDamage = 0;

            for(Raycast ray : livingEntityHitMap.get(victim)){
                applyPoints(victim, ray);
                if(victim.isDead()) continue;
                totalDamage += gunReference.getDamage();
            }

            gunDamage(victim, totalDamage);
        }
    }

    public void processSingeLivingEntityShot(LivingEntity victim, Raycast ray){ //Used for when only one ray is shot, simply damages enemy
        if(victim.isDead()) return;
        gunDamage(victim, gunReference.damage);
        applyPoints(victim, ray);
    }

    public void gunDamage(LivingEntity victim, double damage){ //Damages entities with the gun
        if(victim.getHealth() - damage <= 0){
            victim.damage(damage, p);
        }else{
            victim.damage(damage);
            victim.setNoDamageTicks(1);
        }
    }

    public void applyPoints(LivingEntity victim, Raycast ray){
        if(victim.isDead()) return;

        if(ray.isHeadshot()){
            p.getWorld().spawnParticle(Particle.GLOW_SQUID_INK, ray.getFinalLoc(), 5, 0, 0, 0, 0); //TEMPORARY HEADSHOT DETECTION
            p.playSound(p, Sound.ENTITY_ARROW_HIT_PLAYER, 1, 2);
        }

        int totalPoints = 0;

        gameManager.getPlayerDataManager().increasePoints(p, 10);
        totalPoints += 10;

        if(victim.getHealth() - gunReference.getDamage() <= 0){
            if(ray.isHeadshot()){
                gameManager.getPlayerDataManager().increasePoints(p, 90); //Ten less since they get the 10 points from the hit
                totalPoints += 90;
            }else{
                gameManager.getPlayerDataManager().increasePoints(p, 50);
                totalPoints += 50;
            }
        }

        new PointDisplay(plugin, p, "+" + totalPoints, ray.getFinalLoc(), 2);
    }

    //-----PROCESSING BLOCK ENTITIES BEING SHOT-------

    public void blockEntityShot(Raycast ray){
        //idk something
    }

    public void blockShotLanded(Raycast ray){
        Block blockLanded = ray.getBlockFound();
        //BlockShotHelpers.openDoorIfDoor(blockLanded);
    }

    public void fullCancel(){
        shootingManager.removeFromMap(p.getUniqueId());
        if(!gameManager.getPlayerDataManager().getStatus(p).equals(Status.RELOADING)){
            AnimationManager.startIdleAnimation(p, gunReference);
            gameManager.getPlayerDataManager().setStatus(p, Status.IDLE);
        }
        resetZoom();
        cancel();
    }

    public void setZoom(){
        if(p.isSneaking()){
            recoiler.zoomOutADS();
        }else{
            recoiler.zoomOut();
        }
    }

    public void resetZoom(){
        if(p.isSneaking()){
            recoiler.normalZoomADS();
        }else{
            recoiler.normalZoom();
        }
    }

    public void muzzleParticleSpawn(){
        Location muzzle = gunReference.getGunSmokeLocation(p);
        Particle.DustOptions white = new Particle.DustOptions(Color.WHITE, 0.35f);
        Color brightTeamColor = Color.fromRGB(0x4f4e3b);

        brightTeamColor.setRed(Math.min(brightTeamColor.getRed() + 100, 255));
        brightTeamColor.setBlue(Math.min(brightTeamColor.getBlue() + 100, 255));
        brightTeamColor.setGreen(Math.min(brightTeamColor.getGreen() + 100, 255));

        Particle.DustOptions brightTeamColorDust = new Particle.DustOptions(brightTeamColor, 0.35f);

        p.getWorld().spawnParticle(Particle.DUST, muzzle, 3, 0, 0, 0, 0, white, true);
        p.getWorld().spawnParticle(Particle.DUST, muzzle, 2, 0, 0, 0, 0, brightTeamColorDust, true);
    }
}

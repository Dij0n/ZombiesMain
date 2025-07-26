package dijon.zombiesMain.Entities.CustomEntities.Enemies.Zombie;

import dijon.zombiesMain.Animation.AnimatedRigExtensions.AnimatedMobRig;
import dijon.zombiesMain.Entities.CustomEntities.Enemies.Zombie.Effects.ZombieSpawnEffect;
import dijon.zombiesMain.Entities.EntityManager;
import dijon.zombiesMain.Entities.Templates.CustomMob;
import dijon.zombiesMain.Other.ScheduleHelper;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Husk;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

public class Zombie extends CustomMob<ZombieAnimator> {

    ZombieState state;

    int randomType = (int) (Math.floor((Math.random() * 4)) + 1);
    double randomSpeed = Math.random();

    public Zombie() {
        super("zombie");
        state = ZombieState.SPAWN;
    }

    @Override
    public void summon(Location location){
        rig = new AnimatedMobRig(location, this);
        org.bukkit.entity.Husk zombie = (Husk) getMob();
        zombie.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, PotionEffect.INFINITE_DURATION, 60));
        zombie.setAdult();

        getAnimator().startSpawn();
        new ZombieSpawnEffect(location.clone().add(new Vector(0, -1, 0)));
        ScheduleHelper.runLater(this::postSpawn, 75);
    }

    private void postSpawn(){
        getMob().clearActivePotionEffects();
        if(randomSpeed > 0.5){
            getMob().addPotionEffect(new PotionEffect(PotionEffectType.SPEED, PotionEffect.INFINITE_DURATION, 1));
        }
        state = ZombieState.IDLE;
    }

    @Override
    public EntityType getEntityType() {
        return EntityType.HUSK;
    }

    @Override
    public void onAttack(EntityDamageByEntityEvent e) {
        if(state == ZombieState.SPAWN || state == ZombieState.DIE) return;

        getAnimator().startAttack();
    }

    @Override
    public void onDamage(EntityDamageEvent e){

        if(state == ZombieState.SPAWN){
            e.setCancelled(true);
            return;
        }

        getAnimator().startDamage();
        ScheduleHelper.runLater(()->{
            Vector vector = getMob().getVelocity();
            vector.setY(0);
            getMob().setVelocity(vector);
        }, 2);
    }

    @Override
    public void updateData() {
        LivingEntity entity = this.getMob();

        if(state == ZombieState.SPAWN || state == ZombieState.DIE) return;

        getAnimator().update();

        if(entity.getForwardsMovement() > 0){
            getAnimator().startMove();
        }else{
            getAnimator().startIdle();
        }
    }

    @Override
    public void onDeath(EntityDeathEvent e) {
        state = ZombieState.DIE;
        getAnimator().startDeath();
        ScheduleHelper.runLater(()->{
            EntityManager.removeCustomEntity(this);
        }, 100);
    }

    @Override
    public void orient() {
        float target = normalizeBodyYaw(getMob().getBodyYaw());
        float current = getRig().getRigRotation();
        float diff = target - current;
        float set = current + (diff * 0.3f);

        if(Math.abs(diff) > 10) set = target;

        getRig().rotateRig(set, 0);
    }

    public void setState(ZombieState state){
        this.state = state;
    }

    @Override
    public ZombieAnimator createAnimator() {
        return new ZombieAnimator(this, rig, randomType, randomSpeed);
    }

    @Override
    public ZombieAnimator getAnimator() {
        animator.setRigReference(rig);
        return animator;
    }

    private float normalizeBodyYaw(float yaw) {
        if(yaw >= 0 && yaw < 180) return yaw;

        return yaw - 360;
    }
}

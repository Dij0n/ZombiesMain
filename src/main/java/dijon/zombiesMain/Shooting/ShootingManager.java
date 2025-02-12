package dijon.zombiesMain.Shooting;

import dijon.zombiesMain.Animation.AnimationManager;
import dijon.zombiesMain.Data.GameManager;
import dijon.zombiesMain.Data.Status;
import dijon.zombiesMain.Shooting.Guns.Gun;
import dijon.zombiesMain.Shooting.Shooters.ShooterRunnable;
import dijon.zombiesMain.Shooting.Shooters.SpecialShooters.SemiAutoShooter;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Set;
import java.util.UUID;

public class ShootingManager {

    GameManager gameManager;
    ZombiesMain plugin;
    private final HashMap<UUID, ShooterRunnable> holdMap = new HashMap<>();

    public ShootingManager(GameManager gameManager){
        this.gameManager = gameManager;
        plugin = ZombiesMain.instance;
    }

    public void startOrContinueShooting(Player player){
        ItemStack item = player.getInventory().getItemInMainHand();
        Status status = gameManager.getPlayerDataManager().getStatus(player);


        if (!Gun.isGun(item)){
            cancelShooting(player.getUniqueId());
            return;
        }
        if(gameManager.getPlayerDataManager().getCurrentlyEquipped(player) == null){
            cancelShooting(player.getUniqueId());
            return;
        }

        if(status.equals(Status.RELOADING)) return;
        gameManager.getPlayerDataManager().setStatus(player, Status.SHOOTING);

        refreshHolder(player);
        addHolder(player, gameManager.getPlayerDataManager().getCurrentlyEquipped(player));
    }

    public void refreshHolder(Player p){
        if(!holdMap.containsKey(p.getUniqueId())) return;
        holdMap.get(p.getUniqueId()).refresh();
    }

    public void addHolder(Player p, Gun currentlyEquipped){
        if(holdMap.containsKey(p.getUniqueId())) return;

        if(currentlyEquipped.isSemiAuto()){
            holdMap.put(p.getUniqueId(), new SemiAutoShooter(plugin, gameManager, this, p, currentlyEquipped));
        }else{
            holdMap.put(p.getUniqueId(), new ShooterRunnable(plugin, gameManager, this, p, currentlyEquipped));
        }
    }

    public void cancelShooting(UUID uuid){
        if(holdMap.containsKey(uuid)){
            holdMap.get(uuid).fullCancel();
        }
        holdMap.remove(uuid);
    }

    public void removeFromMap(UUID uuid){
        holdMap.remove(uuid);
    }

    public void reloadAttempt(Player p){

        if(gameManager.getPlayerDataManager().getCurrentlyEquipped(p) == null) return;

        Gun gun = gameManager.getPlayerDataManager().getCurrentlyEquipped(p);

        if(gun.getClipAmmo() >= gun.getMaxClipAmmo()) return;
        if(gameManager.getPlayerDataManager().getStatus(p).equals(Status.RELOADING)) return;

        long reloadTicks = (long) (gun.getAnimationTimes().getReloadTime() * 20);

        gameManager.getPlayerDataManager().setStatus(p, Status.RELOADING);

        //PRE-RELOAD EFFECTS

        AnimationManager.startReloadAnimation(p, gun);

        //POST-RELOAD EFFECTS

        Bukkit.getScheduler().runTaskLater(plugin, () -> {

            //Checks to make sure you're still holding the gun
            if(GameManager.instance.getPlayerDataManager().getCurrentlyEquipped(p) == null) return;
            if(!GameManager.instance.getPlayerDataManager().getCurrentlyEquipped(p).getGunId().equals(gun.getGunId())) return;

            p.playSound(p, Sound.BLOCK_WOODEN_TRAPDOOR_OPEN, 10, 0.75f);
            gameManager.getPlayerDataManager().setStatus(p, Status.IDLE);
            gun.reload();
            AnimationManager.startIdleAnimation(p, gun);
        }, reloadTicks);


    }

}

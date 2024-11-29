package dijon.zombiesMain.Shooting;

import dijon.zombiesMain.Data.GameManager;
import dijon.zombiesMain.Guns.Gun;
import dijon.zombiesMain.Shooting.Shooters.ShooterRunnable;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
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
        if (!Gun.isGun(item)){
            cancelShooting(player.getUniqueId());
            return;
        }
        if(gameManager.getPlayerDataManager().getCurrentlyEquipped(player) == null){
            cancelShooting(player.getUniqueId());
            return;
        }

        refreshHolder(player);
        addHolder(player, gameManager.getPlayerDataManager().getCurrentlyEquipped(player));
    }

    public void refreshHolder(Player p){
        if(!holdMap.containsKey(p.getUniqueId())) return;
        holdMap.get(p.getUniqueId()).refresh();
    }

    public void addHolder(Player p, Gun currentlyEquipped){
        if(holdMap.containsKey(p.getUniqueId())) return;
        holdMap.put(p.getUniqueId(), new ShooterRunnable(plugin, gameManager, this, p, currentlyEquipped));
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
        if(getStatus(p).equals(Status.RELOADING)) return;

        long reloadTicks = (long) (getMainGun(p).getReloadTime() * 20);

        if(PlayerDataManager.hasPerk(p, PerkType.SPEEDCOLA)){ //PERK CHECK
            reloadTicks /= 2;
        }

        if(PlayerDataManager.hasPerk(p, PerkType.ELECTRICCHERRY)){ //PERK CHECK
            p.getWorld().strikeLightning(p.getLocation());
        }

        setStatus(p, Status.RELOADING);

        //PRE-RELOAD EFFECTS

        p.playSound(p, Sound.BLOCK_WOODEN_TRAPDOOR_CLOSE, 10, 0.75f);
        p.getWorld().spawnParticle(getMainGun(p).getParticle(), getGunSmokeLocation(p), 5, new Particle.DustOptions(Color.SILVER, 1.0F));

        //POST-RELOAD EFFECTS

        Bukkit.getScheduler().runTaskLater(PluginGrabber.plugin, () -> {
            p.playSound(p, Sound.BLOCK_WOODEN_TRAPDOOR_OPEN, 10, 0.75f);
            p.getWorld().spawnParticle(getMainGun(p).getParticle(), getGunSmokeLocation(p), 5, new Particle.DustOptions(Color.YELLOW, 1.0F));
            setStatus(p, Status.IDLE);
            getMainGun(p).reload();
        }, reloadTicks);


    }

}

package dijon.zombiesMain.Items.Guns.Shooting;

import dijon.zombiesMain.Animation.AnimationManager;
import dijon.zombiesMain.Animation.AnimationStatus;
import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerDropItemEvent;

public class InspectListener implements Listener {

    public InspectListener(ZombiesMain plugin) {
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void inspectKeyPress(PlayerDropItemEvent e){
        Player p = e.getPlayer();

        if(Gun.isGun(e.getItemDrop().getItemStack()) && PlayerDataManager.getCurrentlyEquipped(p) != null){

            e.setCancelled(true);

            Gun gun = Gun.getGunOffItemStack(e.getItemDrop().getItemStack());
            long inspectTicks = (long) (gun.getAnimationTimes().getInspectTime() * 20);

            if(AnimationManager.getCurrentAnimationStatus(e.getPlayer()).equals(AnimationStatus.INSPECTING)) return;

            gun.playInspectSound(p);
            AnimationManager.startInspectAnimation(e.getPlayer(), gun);

            Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{
                if(AnimationManager.getCurrentAnimationStatus(e.getPlayer()).equals(AnimationStatus.INSPECTING)){
                    AnimationManager.startIdleAnimation(e.getPlayer(), gun);
                }
            }, inspectTicks);

        }
    }

}

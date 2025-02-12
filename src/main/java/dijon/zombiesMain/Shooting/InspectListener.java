package dijon.zombiesMain.Shooting;

import dijon.zombiesMain.Animation.AnimationManager;
import dijon.zombiesMain.Animation.AnimationStatus;
import dijon.zombiesMain.Data.GameManager;
import dijon.zombiesMain.Shooting.Guns.Gun;
import dijon.zombiesMain.Templates.BasicListener;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;

public class InspectListener extends BasicListener {

    public InspectListener(ZombiesMain plugin, GameManager gameManager) {
        super(plugin, gameManager);
    }

    @EventHandler
    public void inspectKeyPress(PlayerDropItemEvent e){
        Player p = e.getPlayer();

        if(Gun.isGun(e.getItemDrop().getItemStack()) && gameManager.getPlayerDataManager().getCurrentlyEquipped(p) != null){

            e.setCancelled(true);

            Gun gun = Gun.getGunOffItemStack(e.getItemDrop().getItemStack());
            long inspectTicks = (long) (gun.getAnimationTimes().getInspectTime() * 20);

            if(AnimationManager.getCurrentAnimationStatus(e.getPlayer()).equals(AnimationStatus.INSPECTING)) return;

            AnimationManager.startInspectAnimation(e.getPlayer(), gun);

            Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{
                if(AnimationManager.getCurrentAnimationStatus(e.getPlayer()).equals(AnimationStatus.INSPECTING)){
                    AnimationManager.startIdleAnimation(e.getPlayer(), gun);
                }
            }, inspectTicks);

        }
    }

}

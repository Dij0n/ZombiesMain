package dijon.zombiesMain.Items.Guns.Shooting;

import dijon.zombiesMain.Data.GlobalManager;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Templates.BasicListener;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;

public class ReloadListener extends BasicListener {

    public ReloadListener(ZombiesMain plugin, GlobalManager globalManager) {
        super(plugin, globalManager);
    }

    @EventHandler
    public void reloadKeyPress(PlayerSwapHandItemsEvent e){
        Player p = e.getPlayer();

        if(Gun.isGun(e.getOffHandItem()) && globalManager.getPlayerDataManager().getCurrentlyEquipped(p) != null){

            globalManager.getPlayerDataManager().getCurrentlyEquipped(p).reloadAttempt();

            e.setCancelled(true);
        }
    }

}

package dijon.zombiesMain.Items.Guns.Shooting;

import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;

import java.util.List;

public class ReloadListener implements Listener {

    public ReloadListener(ZombiesMain plugin) {
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void reloadKeyPress(PlayerSwapHandItemsEvent e){
        Player p = e.getPlayer();

        if(Gun.isGun(e.getOffHandItem()) && PlayerDataManager.getCurrentlyEquipped(p) != null){

            PlayerDataManager.getCurrentlyEquipped(p).reloadAttempt();

            e.setCancelled(true);
        }
    }

}

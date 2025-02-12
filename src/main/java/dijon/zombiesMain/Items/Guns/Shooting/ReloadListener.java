package dijon.zombiesMain.Items.Guns.Shooting;

import dijon.zombiesMain.Data.GameManager;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Templates.BasicListener;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;

public class ReloadListener extends BasicListener {

    public ReloadListener(ZombiesMain plugin, GameManager gameManager) {
        super(plugin, gameManager);
    }

    @EventHandler
    public void reloadKeyPress(PlayerSwapHandItemsEvent e){
        Player p = e.getPlayer();

        if(Gun.isGun(e.getOffHandItem()) && gameManager.getPlayerDataManager().getCurrentlyEquipped(p) != null){

            gameManager.getPlayerDataManager().getCurrentlyEquipped(p).reloadAttempt();

            e.setCancelled(true);
        }
    }

}

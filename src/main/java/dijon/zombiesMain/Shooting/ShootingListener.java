package dijon.zombiesMain.Shooting;

import dijon.zombiesMain.Data.GameManager;
import dijon.zombiesMain.Templates.BasicListener;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;

public class ShootingListener extends BasicListener {

    public ShootingListener(ZombiesMain plugin, GameManager gameManager){
        super(plugin, gameManager);
    }

    @EventHandler
    public void detectShoot(PlayerInteractEvent e){

        if(e.getAction().equals(Action.RIGHT_CLICK_AIR) || e.getAction().equals(Action.RIGHT_CLICK_BLOCK)){
            gameManager.getShootingManager().startOrContinueShooting(e.getPlayer());
        }

    }


}

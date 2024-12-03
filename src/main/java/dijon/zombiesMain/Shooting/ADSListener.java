package dijon.zombiesMain.Shooting;

import dijon.zombiesMain.Data.GameManager;
import dijon.zombiesMain.Protocol.Recoiler;
import dijon.zombiesMain.Templates.BasicListener;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerToggleSneakEvent;

public class ADSListener extends BasicListener {

    public ADSListener(ZombiesMain plugin, GameManager gameManager) {
        super(plugin, gameManager);
    }

    @EventHandler
    public void adsActivate(PlayerToggleSneakEvent e){
        Recoiler r = new Recoiler(e.getPlayer());

        if(gameManager.getPlayerDataManager().getCurrentlyEquipped(e.getPlayer()) != null){
            if(e.isSneaking()){
                r.normalZoomADS();
            }else{
                r.normalZoom();
            }
        }
    }


}

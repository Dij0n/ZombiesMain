package dijon.zombiesMain.Items.Guns.Shooting;

import dijon.zombiesMain.Animation.AnimationManager;
import dijon.zombiesMain.Data.GlobalManager;
import dijon.zombiesMain.Protocol.Recoiler;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Templates.BasicListener;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerToggleSneakEvent;

public class ADSListener extends BasicListener {

    public ADSListener(ZombiesMain plugin, GlobalManager globalManager) {
        super(plugin, globalManager);
    }

    @EventHandler
    public void adsActivate(PlayerToggleSneakEvent e){
        Recoiler r = new Recoiler(e.getPlayer());

        if(globalManager.getPlayerDataManager().getCurrentlyEquipped(e.getPlayer()) != null){
            if(e.isSneaking()){
                AnimationManager.startScoping(e.getPlayer(), Gun.getGunOffItemStack(e.getPlayer().getInventory().getItemInMainHand()));
                r.normalZoomADS();
            }else{
                AnimationManager.stopScoping(e.getPlayer(), Gun.getGunOffItemStack(e.getPlayer().getInventory().getItemInMainHand()));
                r.normalZoom();
            }
        }
    }


}

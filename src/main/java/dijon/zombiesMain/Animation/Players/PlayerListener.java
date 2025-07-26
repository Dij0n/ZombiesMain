package dijon.zombiesMain.Animation.Players;

import dijon.zombiesMain.Animation.AnimationManager;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerToggleSprintEvent;

import java.util.List;

public class PlayerListener implements Listener {

    public PlayerListener(ZombiesMain plugin){
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }


    @EventHandler
    public void onRun(PlayerToggleSprintEvent e){

        if(AnimationManager.getPlayerModel(e.getPlayer()) == null) return;

        if(e.getPlayer().isSprinting()){
            AnimationManager.playPlayerAnimation(e.getPlayer(), "idle");
        }else{
            AnimationManager.playPlayerAnimation(e.getPlayer(), "run");
        }
    }



}

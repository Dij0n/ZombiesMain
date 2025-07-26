package dijon.zombiesMain.Data.Players;

import dijon.zombiesMain.Animation.AnimationManager;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerJoinEventHandler implements Listener {

    public PlayerJoinEventHandler(ZombiesMain plugin){
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        PlayerDataManager.registerPlayer(event.getPlayer().getUniqueId());
    }

    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent e){
        if(AnimationManager.getAnimatedHeldRig(e.getPlayer()) != null){
            AnimationManager.getAnimatedHeldRig(e.getPlayer()).getCustomAnimatedItem().getAnimator(e.getPlayer()).removeRig();
        }
        //HUDDisplay.playerLeave(e.getPlayer());
    }

}

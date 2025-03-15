package dijon.zombiesMain.Data.Players;

import dijon.zombiesMain.HUD.HUDDisplay;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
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
        if(PlayerDataManager.getAnimatedRig(e.getPlayer()) != null){
            PlayerDataManager.getAnimatedRig(e.getPlayer()).getCustomAnimatedItem().getAnimator(e.getPlayer()).removeRig();
        }
        //HUDDisplay.playerLeave(e.getPlayer());
    }

}

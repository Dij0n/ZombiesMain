package dijon.zombiesMain.Data.Players;

import dijon.zombiesMain.Data.GameManager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class PlayerJoinEventHandler implements Listener {

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        GameManager.instance.getPlayerDataManager().registerPlayer(event.getPlayer().getUniqueId());
    }

}

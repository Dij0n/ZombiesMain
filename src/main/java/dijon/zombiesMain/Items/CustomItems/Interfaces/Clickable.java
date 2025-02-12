package dijon.zombiesMain.Items.CustomItems.Interfaces;

import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerInteractEvent;

public interface Clickable {

    void onLeftClick(PlayerInteractEvent e);
    void onRightClick(PlayerInteractEvent e);
}

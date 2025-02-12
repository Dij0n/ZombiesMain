package dijon.zombiesMain.Items.CustomItems.Interfaces;

import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerToggleSneakEvent;

public interface Crouchable {

    void onCrouch(PlayerToggleSneakEvent e);
    void onUncrouch(PlayerToggleSneakEvent e);

}

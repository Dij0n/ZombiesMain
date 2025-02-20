package dijon.zombiesMain.Entities.CustomEntities;

import dijon.zombiesMain.Entities.Templates.CustomEntity;
import dijon.zombiesMain.Entities.Templates.CustomInteractableEntity;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerInteractEntityEvent;

public class MysteryBox extends CustomInteractableEntity {

    public MysteryBox() {
        super("mysterybox");
    }

    @Override
    public void onInteract(PlayerInteractEntityEvent e) {
        e.getPlayer().sendMessage("Hello!" + getEntityUUID());
    }
}

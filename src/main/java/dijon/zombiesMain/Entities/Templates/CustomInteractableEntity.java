package dijon.zombiesMain.Entities.Templates;

import dijon.zombiesMain.Animation.AnimatedRig;
import dijon.zombiesMain.Data.Keys;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Interaction;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.persistence.PersistentDataType;

public abstract class CustomInteractableEntity extends CustomEntity{

    Interaction interaction;
    public float horiWidth;
    public float vertiWidth;

    public CustomInteractableEntity(String entityID) {
        super(entityID);
    }

    @Override
    public void summon(Location location){
        rig = new AnimatedRig(location, entityID);
        interaction = (Interaction) location.getWorld().spawnEntity(location, EntityType.INTERACTION);
        interaction.setInteractionHeight(vertiWidth);
        interaction.setInteractionWidth(horiWidth);
        interaction.getPersistentDataContainer().set(Keys.CUSTOMENTITY.key(), PersistentDataType.STRING, entityUUID.toString());
    }

    @Override
    public void removeRig(){
        rig.killRig();
        interaction.remove();
    }

    public abstract void onInteract(PlayerInteractEntityEvent e);
}

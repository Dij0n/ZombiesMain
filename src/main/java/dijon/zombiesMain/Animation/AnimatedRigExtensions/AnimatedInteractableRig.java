package dijon.zombiesMain.Animation.AnimatedRigExtensions;

import dijon.zombiesMain.Animation.AnimatedRig;
import dijon.zombiesMain.Animation.AnimationCommands;
import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Entities.Templates.CustomEntity;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Interaction;
import org.bukkit.persistence.PersistentDataType;

public class AnimatedInteractableRig extends AnimatedRig {

    Interaction interaction;

    public AnimatedInteractableRig(Location spawnLocation, CustomEntity customEntity, float horiWidth, float vertiWidth) {
        super(spawnLocation, customEntity);
        interaction = (Interaction) spawnLocation.getWorld().spawnEntity(spawnLocation, EntityType.INTERACTION);
        interaction.setInteractionWidth(horiWidth);
        interaction.setInteractionHeight(vertiWidth);
        interaction.getPersistentDataContainer().set(Keys.CUSTOM_ENTITY_INTERACTION.key(), PersistentDataType.STRING, customEntity.getEntityUUID().toString());
    }

    @Override
    public void killRig(){
        AnimationCommands.removeRig(rigUUID, entityID);
        interaction.remove();
    }
}

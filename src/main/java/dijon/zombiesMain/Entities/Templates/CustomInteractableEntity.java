package dijon.zombiesMain.Entities.Templates;

import dijon.zombiesMain.Animation.AnimatedRigExtensions.AnimatedRig;
import dijon.zombiesMain.Data.Keys;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Interaction;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.persistence.PersistentDataType;

public abstract class CustomInteractableEntity<AnimatorType extends EntityAnimator> extends CustomEntity<AnimatorType>{

    public float horiWidth;
    public float vertiWidth;
    public Interaction interaction;

    public CustomInteractableEntity(String entityID, float horiWidth, float vertiWidth) {
        super(entityID);
        this.horiWidth = horiWidth;
        this.vertiWidth = vertiWidth;
    }

    @Override
    public void summon(Location location) {
        super.summon(location);
        interaction = (Interaction) location.getWorld().spawnEntity(location, EntityType.INTERACTION);
        interaction.setInteractionWidth(horiWidth);
        interaction.setInteractionHeight(vertiWidth);
        interaction.getPersistentDataContainer().set(Keys.CUSTOM_ENTITY_INTERACTION, PersistentDataType.STRING, this.getEntityUUID().toString());
    }

    public abstract void onInteract(PlayerInteractEntityEvent e);

    @Override
    public void removeRig() {
        super.removeRig();
        interaction.remove();
    }
}

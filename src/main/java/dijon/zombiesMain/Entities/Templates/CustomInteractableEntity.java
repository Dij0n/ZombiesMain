package dijon.zombiesMain.Entities.Templates;

import dijon.zombiesMain.Animation.AnimatedRigExtensions.AnimatedInteractableRig;
import dijon.zombiesMain.Animation.AnimatedRigExtensions.AnimatedMobRig;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerInteractEntityEvent;

public abstract class CustomInteractableEntity<AnimatorType extends EntityAnimator> extends CustomEntity<AnimatedInteractableRig, AnimatorType>{

    public float horiWidth;
    public float vertiWidth;

    public CustomInteractableEntity(String entityID, float horiWidth, float vertiWidth) {
        super(entityID);
        this.horiWidth = horiWidth;
        this.vertiWidth = vertiWidth;
    }

    @Override
    public AnimatedInteractableRig createRig(Location location) {
        return new AnimatedInteractableRig(location, this, horiWidth, vertiWidth);
    }

    public abstract void onInteract(PlayerInteractEntityEvent e);
}

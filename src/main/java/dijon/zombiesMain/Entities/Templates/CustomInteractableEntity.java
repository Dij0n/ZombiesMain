package dijon.zombiesMain.Entities.Templates;

import dijon.zombiesMain.Animation.AnimatedRigExtensions.AnimatedInteractableRig;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerInteractEntityEvent;

public abstract class CustomInteractableEntity extends CustomEntity{

    public float horiWidth;
    public float vertiWidth;

    public CustomInteractableEntity(String entityID, float horiWidth, float vertiWidth) {
        super(entityID);
        this.horiWidth = horiWidth;
        this.vertiWidth = vertiWidth;
    }

    @Override
    public void summon(Location location){
        rig = new AnimatedInteractableRig(location, this, horiWidth, vertiWidth);
    }

    public abstract void onInteract(PlayerInteractEntityEvent e);
}

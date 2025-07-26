package dijon.zombiesMain.Entities.Templates;

import dijon.zombiesMain.Animation.AnimatedRigExtensions.AnimatedRig;
import org.bukkit.Location;

import javax.swing.text.html.parser.Entity;
import java.util.HashMap;
import java.util.UUID;

public abstract class CustomEntity<RigType extends AnimatedRig, AnimatorType extends EntityAnimator> {

    public HashMap<String, Double> localAnimationMap = new HashMap<>();

    public String entityID;
    public RigType rig;
    public AnimatorType animator;
    public UUID entityUUID;
    public boolean removed = false;

    public abstract RigType createRig(Location location);
    public abstract AnimatorType createAnimator();

    public CustomEntity(String entityID){
        this.entityID = entityID;
        this.entityUUID = UUID.randomUUID();
        this.animator = createAnimator();
    }

    public abstract AnimatorType getAnimator();

    public HashMap<String, Double> getAnimationTime(){
        return localAnimationMap;
    }

    public void summon(Location location){
        if (rig != null) {
            throw new IllegalStateException("Custom Entity already summoned");
        }
        rig = createRig(location);
    }

    public UUID getEntityUUID(){
        return entityUUID;
    }
    public String getEntityID(){
        return entityID;
    }

    public void removeRig(){
        removed = true;
        rig.killRig();
    }

    public Location getLocation(){
        return rig.getLocation();
    }

    public boolean isRemoved(){
        return removed;
    }

    public AnimatedRig getRig() {
        return rig;
    }
}

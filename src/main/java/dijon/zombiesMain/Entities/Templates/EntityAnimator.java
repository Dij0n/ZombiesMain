package dijon.zombiesMain.Entities.Templates;

import dijon.zombiesMain.Animation.AnimatedRig;
import org.bukkit.Location;

public class EntityAnimator {

    public AnimatedRig rigReference;
    public String entityID;

    public EntityAnimator(AnimatedRig rig, String entityID){
        this.rigReference = rig;
        this.entityID = entityID;
    }

    public void setRigReference(AnimatedRig rig){
        this.rigReference = rig;
    }

}

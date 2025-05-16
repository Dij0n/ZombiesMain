package dijon.zombiesMain.Entities.Templates;

import dijon.zombiesMain.Animation.AnimatedRig;
import org.bukkit.Location;

public class EntityAnimator {

    public AnimatedRig rigReference;

    public EntityAnimator(AnimatedRig rig){
        this.rigReference = rig;
    }

    public void setRigReference(AnimatedRig rig){
        this.rigReference = rig;
    }


}

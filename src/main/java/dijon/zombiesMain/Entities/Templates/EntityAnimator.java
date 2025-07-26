package dijon.zombiesMain.Entities.Templates;

import dijon.zombiesMain.Animation.AnimatedRigExtensions.AnimatedRig;

public class EntityAnimator {

    public AnimatedRig rigReference;

    public EntityAnimator(AnimatedRig rig){
        this.rigReference = rig;
    }

    public void setRigReference(AnimatedRig rig){
        this.rigReference = rig;
    }


}

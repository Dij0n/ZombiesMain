package dijon.zombiesMain.Entities.CustomEntities;

import dijon.zombiesMain.Animation.AnimatedRig;
import dijon.zombiesMain.Entities.Templates.EntityAnimator;

public class MysteryBoxAnimator extends EntityAnimator {

    public MysteryBoxAnimator(AnimatedRig rig) {
        super(rig, "mysterybox");
    }

    public void idleAnimation(){
        rigReference.playAnimation("idle");
    }

    public void openAnimation(){
        rigReference.playAnimation("open");
    }

    public void idleOpenAnimation(){
        rigReference.playAnimation("idleopen");
    }

    public void closeAnimation(){
        rigReference.playAnimation("close");
    }
}

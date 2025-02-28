package dijon.zombiesMain.Entities.CustomEntities.PerkMachines.Templates;

import dijon.zombiesMain.Animation.AnimatedRig;
import dijon.zombiesMain.Entities.Templates.EntityAnimator;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;

public class PerkMachineAnimator extends EntityAnimator {

    PerkMachine entity;

    public PerkMachineAnimator(PerkMachine entity, AnimatedRig rig, String entityID) {
        super(rig, entityID);
        this.entity = entity;
    }

    public void getPerkAnimation(){

        long duration = (long) (entity.getAnimationTime().get("getPerk") * 20);

        rigReference.playAnimation("getdrink");
        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{
            rigReference.playAnimation("idle");
        }, duration);
    }



}

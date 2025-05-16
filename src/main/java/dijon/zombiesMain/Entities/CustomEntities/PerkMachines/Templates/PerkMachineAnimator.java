package dijon.zombiesMain.Entities.CustomEntities.PerkMachines.Templates;

import dijon.zombiesMain.Animation.AnimatedRig;
import dijon.zombiesMain.Entities.Templates.EntityAnimator;
import dijon.zombiesMain.Other.ScheduleHelper;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;

public class PerkMachineAnimator extends EntityAnimator {

    PerkMachine entity;

    public PerkMachineAnimator(PerkMachine entity, AnimatedRig rig) {
        super(rig);
        this.entity = entity;
    }

    public void playPerkAnimation(){
        long duration = (long) (entity.getAnimationTime().get("getPerk") * 20);

        rigReference.playAnimation("getdrink");
        ScheduleHelper.runLater(()->{
            rigReference.playAnimation("idle");
        }, duration);

    }



}

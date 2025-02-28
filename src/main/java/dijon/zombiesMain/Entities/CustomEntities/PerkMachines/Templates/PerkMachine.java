package dijon.zombiesMain.Entities.CustomEntities.PerkMachines.Templates;

import dijon.zombiesMain.Entities.Templates.CustomInteractableEntity;
import org.bukkit.event.player.PlayerInteractEntityEvent;

public abstract class PerkMachine extends CustomInteractableEntity {

    PerkMachineAnimator animator;

    public PerkMachine(String entityID) {
        super(entityID);
        animator = new PerkMachineAnimator(this, rig, entityID);
    }

    @Override
    public void onInteract(PlayerInteractEntityEvent e) {
        if(rig.getCurrentAnimation().equals("idle")){
            getAnimator().getPerkAnimation();
        }
    }

    @Override
    public PerkMachineAnimator getAnimator() {
        animator.setRigReference(rig);
        return animator;
    }
}

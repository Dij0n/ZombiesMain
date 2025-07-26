package dijon.zombiesMain.Entities.CustomEntities.PerkMachines.Templates;

import dijon.zombiesMain.Data.Perks.Enums.Perk;
import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Entities.Templates.CustomInteractableEntity;
import org.bukkit.Bukkit;
import org.bukkit.event.player.PlayerInteractEntityEvent;

public abstract class PerkMachine extends CustomInteractableEntity<PerkMachineAnimator> {

    PerkMachineAnimator animator;
    Perk perk;

    public PerkMachine(String entityID, Perk perk, float horiWidth, float vertiWidth) {
        super(entityID, horiWidth, vertiWidth);
        this.perk = perk;
    }

    @Override
    public void onInteract(PlayerInteractEntityEvent e) {
        if(PlayerDataManager.hasPerk(e.getPlayer(), perk)) return;
        if(rig.getCurrentAnimation().equals("idle")){
            getAnimator().playPerkAnimation();
            PlayerDataManager.addPerk(e.getPlayer(), perk);
        }
    }

    @Override
    public PerkMachineAnimator getAnimator() {
        animator.setRigReference(rig);
        return animator;
    }

    @Override
    public PerkMachineAnimator createAnimator() {
        return new PerkMachineAnimator(this, rig);
    }
}

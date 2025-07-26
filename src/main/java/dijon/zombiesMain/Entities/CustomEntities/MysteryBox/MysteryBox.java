package dijon.zombiesMain.Entities.CustomEntities.MysteryBox;

import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Entities.Templates.CustomInteractableEntity;
import dijon.zombiesMain.Entities.Templates.EntityAnimator;
import dijon.zombiesMain.Items.ItemManager;
import org.bukkit.Bukkit;
import org.bukkit.event.player.PlayerInteractEntityEvent;

public class MysteryBox extends CustomInteractableEntity<MysteryBoxAnimator> {

    public MysteryBox() {
        super("mysterybox", 2, 2);
    }

    @Override
    public void onInteract(PlayerInteractEntityEvent e) {
        if(rig.getCurrentAnimation().equals("idle")){
            getAnimator().fullOpenAnimation();
        }else if(getAnimator().isRollingOver()){
            getAnimator().earlyCancel();

            String gunID = getAnimator().getRollingGunDisplay().getGunID();
            PlayerDataManager.applyAnimatedHeldToPlayer(e.getPlayer(), gunID);
        }
    }

    public void restart(){
        animator = new MysteryBoxAnimator(this, rig);
    }

    @Override
    public MysteryBoxAnimator createAnimator() {
        return new MysteryBoxAnimator(this, rig);
    }

    @Override
    public MysteryBoxAnimator getAnimator() {
        animator.setRigReference(rig);
        return animator;
    }
}

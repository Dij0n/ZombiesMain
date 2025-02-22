package dijon.zombiesMain.Entities.CustomEntities;

import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Entities.EntityManager;
import dijon.zombiesMain.Entities.Templates.CustomInteractableEntity;
import dijon.zombiesMain.Entities.Templates.EntityAnimator;
import dijon.zombiesMain.Items.ItemManager;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;

public class MysteryBox extends CustomInteractableEntity {

    MysteryBoxAnimator animator;

    public MysteryBox() {
        super("mysterybox");
        animator = new MysteryBoxAnimator(this, rig);
    }

    @Override
    public void onInteract(PlayerInteractEntityEvent e) {
        if(rig.getCurrentAnimation().equals("idle")){
            getAnimator().fullOpenAnimation();
        }else if(getAnimator().isRollingOver()){
            getAnimator().earlyCancel();

            String gunID = getAnimator().getRollingGunDisplay().getGunID();
            PlayerDataManager.applyGunToPlayer(e.getPlayer(), gunID);
        }
    }

    @Override
    public MysteryBoxAnimator getAnimator() {
        animator.setRigReference(rig);
        return animator;
    }
}

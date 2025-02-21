package dijon.zombiesMain.Entities.CustomEntities;

import dijon.zombiesMain.Entities.EntityManager;
import dijon.zombiesMain.Entities.Templates.CustomInteractableEntity;
import dijon.zombiesMain.Entities.Templates.EntityAnimator;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.event.player.PlayerInteractEntityEvent;

import java.util.HashMap;

public class MysteryBox extends CustomInteractableEntity {

    public MysteryBox() {
        super("mysterybox");
    }

    @Override
    public void onInteract(PlayerInteractEntityEvent e) {

        getAnimator().fullOpenAnimation();

    }

    @Override
    public MysteryBoxAnimator getAnimator() {
        return new MysteryBoxAnimator(this, rig);
    }
}

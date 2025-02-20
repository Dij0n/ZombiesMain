package dijon.zombiesMain.Entities.CustomEntities;

import dijon.zombiesMain.Entities.EntityManager;
import dijon.zombiesMain.Entities.Templates.CustomInteractableEntity;
import dijon.zombiesMain.Entities.Templates.EntityAnimator;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.event.player.PlayerInteractEntityEvent;

public class MysteryBox extends CustomInteractableEntity {

    public MysteryBox() {
        super("mysterybox");
    }

    @Override
    public void onInteract(PlayerInteractEntityEvent e) {
        e.getPlayer().sendMessage("Hello!" + getEntityUUID());
        getAnimator().openAnimation();
        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{
            getAnimator().idleOpenAnimation();
        }, 18);
        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{
            getAnimator().closeAnimation();
        }, 100);
        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{
            EntityManager.removeCustomEntity(this);
        }, 115);
    }

    @Override
    public MysteryBoxAnimator getAnimator() {
        return new MysteryBoxAnimator(rig);
    }
}

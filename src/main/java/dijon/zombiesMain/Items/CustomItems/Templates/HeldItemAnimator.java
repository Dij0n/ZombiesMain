package dijon.zombiesMain.Items.CustomItems.Templates;

import dijon.zombiesMain.Animation.AnimatedRigExtensions.AnimatedHeldRig;
import dijon.zombiesMain.Animation.AnimationManager;
import dijon.zombiesMain.Animation.SoundManager;
import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Other.ScheduleHelper;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

import java.util.UUID;

public class HeldItemAnimator {

    public CustomAnimatedItem item;
    public Player player;

    public HeldItemAnimator(CustomAnimatedItem item, Player player) {
        this.item = item;
        this.player = player;
    }

    public void summonRig(){

        AnimatedHeldRig rig = AnimationManager.getAnimatedHeldRig(player);
        if(rig != null) return;

        rig = new AnimatedHeldRig(player, item);
        rig.playAnimation("unholster");
        SoundManager.playSoundLocally(player.getLocation(), item, ".unholster", 0.3f);

        AnimationManager.setAnimatedHeldRig(player, rig);

        long unHolsterTime = (long) (item.getAnimationTimes().get("unholster") * 20);

        doLater(unHolsterTime, rig, this::startIdleAnimation);
    }

    public void removeRig(){
        SoundManager.playSoundLocally(player.getLocation(), item, ".holster", 0.3f);
        if(AnimationManager.getAnimatedHeldRig(player) != null){
            AnimationManager.removeAnimatedHeldRig(player);
        }
    }

    public void startIdleAnimation(){
        if(AnimationManager.getAnimatedHeldRig(player) == null) return;
        AnimatedHeldRig rig = AnimationManager.getAnimatedHeldRig(player);
        if(!isHoldingAnAnimatedItem(player)) return;

        if(rig.getCurrentAnimation().equals("idle")) return;
        rig.playAnimation("idle");
    }

    public void doLater(long ticks, AnimatedHeldRig rig, Runnable runnable){
        UUID current = rig.getRigUUID();

        ScheduleHelper.runLater(()->{
            if(AnimationManager.getAnimatedHeldRig(player) == null) return;
            if(!AnimationManager.getAnimatedHeldRig(player).getRigUUID().equals(current)) return;

            runnable.run();
        }, ticks);
    }

    public boolean isHoldingAnAnimatedItem(Player player){
        for(Entity entity : player.getPassengers()){
            if(entity.getPersistentDataContainer().has(Keys.AJ_ROOT)){
                return true;
            }
        }
        return false;
    }

}

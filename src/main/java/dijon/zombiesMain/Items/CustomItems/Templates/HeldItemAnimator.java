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
    public AnimatedHeldRig rig;

    public HeldItemAnimator(CustomAnimatedItem item, Player player) {
        this.item = item;
        this.player = player;
        this.rig = AnimationManager.getAnimatedHeldRig(player);
    }

    public void summonRig(){

        if(rig != null) return;

        this.rig = new AnimatedHeldRig(player, item);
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
        if(!animationPlayable(player)) return;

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

    public boolean animationPlayable(Player player){
        if(rig == null) return false;
        return isHoldingAnAnimatedItem(player);
    }

    private boolean isHoldingAnAnimatedItem(Player player){
        for(Entity entity : player.getPassengers()){
            if(entity.getPersistentDataContainer().has(Keys.AJ_HELD)){
                return true;
            }
        }
        return false;
    }

    public String getCurrentStatus(){
        if(AnimationManager.getAnimatedHeldRig(player) == null) return null;
        AnimatedHeldRig rig = AnimationManager.getAnimatedHeldRig(player);
        return rig.getCurrentAnimation();
    }

}

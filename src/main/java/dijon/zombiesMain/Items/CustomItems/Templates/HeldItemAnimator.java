package dijon.zombiesMain.Items.CustomItems.Templates;

import dijon.zombiesMain.Animation.AnimatedRigExtensions.AnimatedHeldRig;
import dijon.zombiesMain.Animation.SoundManager;
import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Other.ScheduleHelper;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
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

        AnimatedHeldRig rig = PlayerDataManager.getAnimatedRig(player);
        if(rig != null) return;

        rig = new AnimatedHeldRig(player, item);
        rig.playAnimation("unholster");
        SoundManager.playSoundLocally(player.getLocation(), item, ".unholster", 0.3f);

        PlayerDataManager.setAnimatedRig(player, rig);

        long unHolsterTime = (long) (item.getAnimationTimes().get("unholster") * 20);

        doLater(unHolsterTime, rig, this::startIdleAnimation);
    }

    public void removeRig(){
        SoundManager.playSoundLocally(player.getLocation(), item, ".holster", 0.3f);
        if(PlayerDataManager.getAnimatedRig(player) != null){
            PlayerDataManager.removeAnimatedRig(player);
        }
    }

    public void startIdleAnimation(){
        if(PlayerDataManager.getAnimatedRig(player) == null) return;
        AnimatedHeldRig rig = PlayerDataManager.getAnimatedRig(player);
        if(player.getPassengers().isEmpty()) return;

        if(rig.getCurrentAnimation().equals("idle")) return;
        rig.playAnimation("idle");
    }

    public void doLater(long ticks, AnimatedHeldRig rig, Runnable runnable){
        UUID current = rig.getRigUUID();

        ScheduleHelper.runLater(()->{
            if(PlayerDataManager.getAnimatedRig(player) == null) return;
            if(!PlayerDataManager.getAnimatedRig(player).getRigUUID().equals(current)) return;

            runnable.run();
        }, ticks);
    }

}

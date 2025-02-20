package dijon.zombiesMain.Items.Guns.BaseGuns;

import dijon.zombiesMain.Animation.AnimatedHeldRig;
import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Items.CustomItems.HeldItemAnimator;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;

import java.util.UUID;

public class GunHeldItemAnimator extends HeldItemAnimator {

    public GunHeldItemAnimator(Gun gun) {
        super(gun, gun.getPlayer());
    }

    @Override
    public void startIdleAnimation(){
        if(PlayerDataManager.getAnimatedRig(player) == null) return;
        AnimatedHeldRig rig = PlayerDataManager.getAnimatedRig(player);
        if(player.getPassengers().isEmpty()) return;

        if(rig.getCurrentAnimation().equals("idle")) return;

        if(player.isSneaking()){
            rig.playAnimation("scopeidle");
        }else{
            rig.playAnimation("idle");
        }
    }

    public void startShootingAnimation(){
        if(PlayerDataManager.getAnimatedRig(player) == null) return;
        AnimatedHeldRig rig = PlayerDataManager.getAnimatedRig(player);

        if(player.isSneaking()){
            rig.playAnimation("scopeshoot");
        }else{
            rig.playAnimation("shoot");
        }
    }

    public void startReloadAnimation(){
        if(PlayerDataManager.getAnimatedRig(player) == null) return;
        AnimatedHeldRig rig = PlayerDataManager.getAnimatedRig(player);
        rig.playAnimation("reload");

        long reloadTicks = (long) (item.getAnimationTimes().get("reload") * 20);
        UUID current = rig.getRigUUID();

        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, () -> {

            if(PlayerDataManager.getAnimatedRig(player) == null) return;
            if(!PlayerDataManager.getAnimatedRig(player).getRigUUID().equals(current)) return;
            AnimatedHeldRig updatedRig = PlayerDataManager.getAnimatedRig(player);

            startIdleAnimation();
        }, reloadTicks);
    }

    public void startInspectAnimation(){
        if(PlayerDataManager.getAnimatedRig(player) == null) return;
        AnimatedHeldRig rig = PlayerDataManager.getAnimatedRig(player);
        if(rig.getCurrentAnimation().equals("inspect")) return;

        rig.playAnimation("inspect");

        long inspectTicks = (long) (item.getAnimationTimes().get("inspect") * 20);

        doLater(inspectTicks, rig, ()->{
            AnimatedHeldRig updatedRig = PlayerDataManager.getAnimatedRig(player);
            updatedRig.playAnimation("idle");
        });
    }

    public void startScoping(){
        if(PlayerDataManager.getAnimatedRig(player) == null) return;
        AnimatedHeldRig rig = PlayerDataManager.getAnimatedRig(player);
        if(rig.getCurrentAnimation().equals("reload")) return;
        if(rig.getCurrentAnimation().equals("inspect")) return;

        rig.playAnimation("scopein");

        long scopeInTime = (long) (item.getAnimationTimes().get("scopein") * 20);

        doLater(scopeInTime, rig, ()->{
            AnimatedHeldRig updatedRig = PlayerDataManager.getAnimatedRig(player);
            if(updatedRig.getCurrentAnimation().equals("shoot") || updatedRig.getCurrentAnimation().equals("scopeshoot")){
                updatedRig.playAnimation("scopeshoot");
            }else{
                updatedRig.playAnimation("scopeidle");
            }
        });
    }

    public void stopScoping(){
        if(PlayerDataManager.getAnimatedRig(player) == null) return;
        AnimatedHeldRig rig = PlayerDataManager.getAnimatedRig(player);
        if(rig.getCurrentAnimation().equals("reload")) return;
        if(rig.getCurrentAnimation().equals("inspect")) return;

        rig.playAnimation("scopeout");

        long scopeOutTime = (long) (item.getAnimationTimes().get("scopeout") * 20);

        doLater(scopeOutTime, rig, ()->{
            AnimatedHeldRig updatedRig = PlayerDataManager.getAnimatedRig(player);
            if(updatedRig.getCurrentAnimation().equals("shoot") || updatedRig.getCurrentAnimation().equals("scopeshoot")){
                updatedRig.playAnimation("shoot");
            }else{
                updatedRig.playAnimation("idle");
            }
        });
    }


    public String getCurrentStatus(){
        if(PlayerDataManager.getAnimatedRig(player) == null) return null;
        AnimatedHeldRig rig = PlayerDataManager.getAnimatedRig(player);
        return rig.getCurrentAnimation();
    }

    public void doLater(long ticks, AnimatedHeldRig rig, Runnable runnable){
        UUID current = rig.getRigUUID();
        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{
            if(PlayerDataManager.getAnimatedRig(player) == null) return;
            if(!PlayerDataManager.getAnimatedRig(player).getRigUUID().equals(current)) return;

            runnable.run();
        }, ticks);
    }



}

package dijon.zombiesMain.Items.Guns.BaseGuns;

import dijon.zombiesMain.Animation.AnimatedHeldRig;
import dijon.zombiesMain.Animation.SoundManager;
import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Items.CustomItems.Templates.HeldItemAnimator;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.Sound;

import java.util.UUID;

public class GunHeldItemAnimator extends HeldItemAnimator {

    Gun gun;
    String gunID;

    public GunHeldItemAnimator(Gun gun) {
        super(gun, gun.getPlayer());
        this.gun = gun;
        this.gunID = gun.getGunId();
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

        SoundManager.playSoundLocally(player, gunID + ".shoot");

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
        SoundManager.playSoundLocally(player, gunID + ".reload");

        long reloadTicks = (long) (item.getAnimationTimes().get(gunID + "reload") * 20);

        doLater(reloadTicks, rig, this::startIdleAnimation);
    }

    public void startInspectAnimation(){
        if(PlayerDataManager.getAnimatedRig(player) == null) return;
        AnimatedHeldRig rig = PlayerDataManager.getAnimatedRig(player);
        if(rig.getCurrentAnimation().equals("inspect")) return;

        rig.playAnimation("inspect");
        SoundManager.playSoundLocally(player, gunID + ".inspect");

        long inspectTicks = (long) (item.getAnimationTimes().get(gunID + "inspect") * 20);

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

        long scopeInTime = (long) (item.getAnimationTimes().get(gunID + "scopein") * 20);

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

        long scopeOutTime = (long) (item.getAnimationTimes().get(gunID + "scopeout") * 20);

        doLater(scopeOutTime, rig, ()->{
            AnimatedHeldRig updatedRig = PlayerDataManager.getAnimatedRig(player);
            if(updatedRig.getCurrentAnimation().equals("shoot") || updatedRig.getCurrentAnimation().equals("scopeshoot")){
                updatedRig.playAnimation("shoot");
            }else if (updatedRig.getCurrentAnimation().equals("reload")){
                //Nothing!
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

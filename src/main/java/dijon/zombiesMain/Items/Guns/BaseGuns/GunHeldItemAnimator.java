package dijon.zombiesMain.Items.Guns.BaseGuns;

import dijon.zombiesMain.Animation.AnimatedRigExtensions.AnimatedHeldRig;
import dijon.zombiesMain.Animation.AnimationManager;
import dijon.zombiesMain.Animation.SoundManager;
import dijon.zombiesMain.Items.CustomItems.Templates.HeldItemAnimator;

public class GunHeldItemAnimator extends HeldItemAnimator {

    Gun gun;
    String gunID;

    public GunHeldItemAnimator(Gun gun) {
        super(gun, gun.getPlayer());
        this.gun = gun;
        this.gunID = gun.getGunId();
    }

    @Override
    public void summonRig(){

        AnimatedHeldRig rig = AnimationManager.getAnimatedHeldRig(player);
        if(rig != null) return;

        rig = new AnimatedHeldRig(player, item);
        rig.playAnimation("unholster");
        SoundManager.playSoundLocally(player.getLocation(), item, ".unholster", 0.3f);

        long unHolsterTime = (long) (item.getAnimationTimes().get("unholster") * 20);

        AnimationManager.setAnimatedHeldRig(player, rig);

        doLater(unHolsterTime, rig, ()->{
            if(player.isSprinting()){
                startRunningAnimation();
            }else{
                startIdleAnimation();
            }
        });
    }

    @Override
    public void startIdleAnimation(){
        if(AnimationManager.getAnimatedHeldRig(player) == null) return;
        AnimatedHeldRig rig = AnimationManager.getAnimatedHeldRig(player);

        if(!isHoldingAnAnimatedItem(player)) return;
        if(rig.getCurrentAnimation().equals("idle")) return;

        player.setFoodLevel(20);

        if(player.isSneaking()){
            rig.playAnimation("scopeidle");
            return;
        }else{
            rig.playAnimation("idle");
        }

    }

    public void startRunningAnimation(){
        if(AnimationManager.getAnimatedHeldRig(player) == null) return;
        AnimatedHeldRig rig = AnimationManager.getAnimatedHeldRig(player);
        if(!isHoldingAnAnimatedItem(player)) return;
        if(rig.getCurrentAnimation().equals("run")) return;

        rig.playAnimation("run");
    }

    public void stopRunningAnimation(){
        if(AnimationManager.getAnimatedHeldRig(player) == null) return;
        AnimatedHeldRig rig = AnimationManager.getAnimatedHeldRig(player);
        if(!isHoldingAnAnimatedItem(player)) return;
        if(!rig.getCurrentAnimation().equals("run")) return;

        startIdleAnimation();
    }

    public void startShootingAnimation(){
        if(AnimationManager.getAnimatedHeldRig(player) == null) return;
        AnimatedHeldRig rig = AnimationManager.getAnimatedHeldRig(player);

        player.setFoodLevel(6);

        if(player.isSneaking()){
            rig.playAnimation("scopeshoot");
        }else{
            rig.playAnimation("shoot");
        }
    }

    public void startReloadAnimation(){
        if(AnimationManager.getAnimatedHeldRig(player) == null) return;
        AnimatedHeldRig rig = AnimationManager.getAnimatedHeldRig(player);
        rig.playAnimation("reload");
        SoundManager.playSoundLocally(player.getLocation(), gun, ".reload", 0.3f);

        player.setFoodLevel(6);

        long reloadTicks = (long) (item.getAnimationTimes().get("reload") * 20);

        doLater(reloadTicks, rig, this::startIdleAnimation);
    }

    public void startInspectAnimation(){
        if(AnimationManager.getAnimatedHeldRig(player) == null) return;
        AnimatedHeldRig rig = AnimationManager.getAnimatedHeldRig(player);
        if(rig.getCurrentAnimation().equals("inspect")) return;

        rig.playAnimation("inspect");
        SoundManager.playSoundLocally(player.getLocation(), gun, ".inspect", 0.3f);

        player.setFoodLevel(6);

        long inspectTicks = (long) (item.getAnimationTimes().get("inspect") * 20);

        doLater(inspectTicks, rig, ()->{
            AnimatedHeldRig updatedRig = AnimationManager.getAnimatedHeldRig(player);
            updatedRig.playAnimation("idle");
            player.setFoodLevel(20);
        });
    }

    public void startScoping(){
        if(AnimationManager.getAnimatedHeldRig(player) == null) return;
        AnimatedHeldRig rig = AnimationManager.getAnimatedHeldRig(player);
        if(rig.getCurrentAnimation().equals("reload")) return;
        if(rig.getCurrentAnimation().equals("inspect")) return;

        rig.playAnimation("scopein");

        player.setFoodLevel(6);

        long scopeInTime = (long) (item.getAnimationTimes().get("scopein") * 20);

        doLater(scopeInTime, rig, ()->{
            AnimatedHeldRig updatedRig = AnimationManager.getAnimatedHeldRig(player);
            if(updatedRig.getCurrentAnimation().equals("shoot") || updatedRig.getCurrentAnimation().equals("scopeshoot")){
                updatedRig.playAnimation("scopeshoot");
            }else{
                updatedRig.playAnimation("scopeidle");
            }
        });
    }

    public void stopScoping(){
        if(AnimationManager.getAnimatedHeldRig(player) == null) return;
        AnimatedHeldRig rig = AnimationManager.getAnimatedHeldRig(player);
        if(rig.getCurrentAnimation().equals("reload")) return;
        if(rig.getCurrentAnimation().equals("inspect")) return;

        rig.playAnimation("scopeout");

        long scopeOutTime = (long) (item.getAnimationTimes().get("scopeout") * 20);

        doLater(scopeOutTime, rig, ()->{
            AnimatedHeldRig updatedRig = AnimationManager.getAnimatedHeldRig(player);
            if(updatedRig.getCurrentAnimation().equals("shoot") || updatedRig.getCurrentAnimation().equals("scopeshoot")){
                updatedRig.playAnimation("shoot");
            }else if (updatedRig.getCurrentAnimation().equals("reload")){
                //Nothing!
            }else if(updatedRig.getCurrentAnimation().equals("run")){
                //Nothing again!
            }else{
                startIdleAnimation();
            }
        });
    }


    public String getCurrentStatus(){
        if(AnimationManager.getAnimatedHeldRig(player) == null) return null;
        AnimatedHeldRig rig = AnimationManager.getAnimatedHeldRig(player);
        return rig.getCurrentAnimation();
    }



}

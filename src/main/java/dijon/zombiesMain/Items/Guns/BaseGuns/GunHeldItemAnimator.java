package dijon.zombiesMain.Items.Guns.BaseGuns;

import dijon.zombiesMain.Animation.AnimatedRigExtensions.AnimatedHeldRig;
import dijon.zombiesMain.Animation.AnimatedRigExtensions.AnimatedRig;
import dijon.zombiesMain.Animation.AnimationManager;
import dijon.zombiesMain.Animation.SoundManager;
import dijon.zombiesMain.Items.CustomItems.Templates.HeldItemAnimator;
import dijon.zombiesMain.Other.ScheduleHelper;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ItemDisplay;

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

        if(rig != null) return;

        this.rig = new AnimatedHeldRig(player, item);
        rig.playAnimation("unholster");
        SoundManager.playSoundLocally(player.getLocation(), item, ".unholster", 0.3f);

        long unHolsterTime = (long) (item.getAnimationTimes().get("unholster") * 20);

        AnimationManager.setAnimatedHeldRig(player, rig);

        ScheduleHelper.runLater(()->{
            showMuzzle(false);
        }, 1);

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
        if(!animationPlayable(player)) return;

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
        if(!animationPlayable(player)) return;

        rig.playAnimation("run", false);
    }

    public void stopRunningAnimation(){
        if(!animationPlayable(player)) return;

        if(!rig.getCurrentAnimation().equals("run")) return;

        startIdleAnimation();
    }

    public void startShootingAnimation(){
        if(!animationPlayable(player)) return;

        player.setFoodLevel(6);

        if(player.isSneaking()){
            rig.playAnimation("scopeshoot");
        }else{
            rig.playAnimation("shoot");
        }
    }

    public void startReloadAnimation(){
        if(!animationPlayable(player)) return;

        rig.playAnimation("reload");
        SoundManager.playSoundLocally(player.getLocation(), gun, ".reload", 0.3f);

        player.setFoodLevel(6);

        long reloadTicks = (long) (item.getAnimationTimes().get("reload") * 20);

        doLater(reloadTicks, rig, this::startIdleAnimation);
    }

    public void startInspectAnimation(){
        if(!animationPlayable(player)) return;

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
        if(!animationPlayable(player)) return;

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
        if(!animationPlayable(player)) return;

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

    //-----------
    //MUZZLE FLASH
    //-----------

    public void muzzleFlash(){
        showMuzzle(true);
        ScheduleHelper.runLater(()->{
            showMuzzle(false);
        }, 2);
    }

    private void showMuzzle(boolean b){
        ItemDisplay itemDisplay = getMuzzleItemDisplay();
        if(itemDisplay == null) return;

        if(b) player.showEntity(ZombiesMain.instance, itemDisplay);
        if(!b) player.hideEntity(ZombiesMain.instance, itemDisplay);
    }

    private ItemDisplay getMuzzleItemDisplay(){
        NamespacedKey key = gun.getMuzzleBarrelModel();
        for(Entity entity : rig.getRoot().getPassengers()){
            if(entity instanceof ItemDisplay itemDisplay){
                if(itemDisplay.getItemStack().getItemMeta().getItemModel().equals(key)){ //UNSAFE BUT FUCK IT WE BALLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLL
                    return itemDisplay;
                }
            }
        }
        return null;
    }








}

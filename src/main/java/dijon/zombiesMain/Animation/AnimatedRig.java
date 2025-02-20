package dijon.zombiesMain.Animation;

import org.bukkit.Location;
import org.bukkit.entity.ItemDisplay;
import org.jetbrains.annotations.ApiStatus;

import java.util.UUID;

public class AnimatedRig {


    //Animated Held Rig stored in PlayerData
    //Custom Items can implement "Animated" which gives them the getAnimator() method
    //getAnimator() returns an HeldItemAnimator object that will have methods that affect the PlayerData's AnimatedHeldRig
    //HeldItemAnimator object also has methods to summon and kill the rig
    //HeldItemAnimator can be extended for more detailed usage


    ItemDisplay root;
    Location spawnLocation;
    String entityID;
    UUID rigUUID;

    String currentAnimation = null;

    public AnimatedRig(Location spawnLocation, String entityID){
        this.entityID = entityID;
        this.spawnLocation = spawnLocation;

        AnimationCommands.summonRig(spawnLocation, entityID);
        attachToRoot();
        this.rigUUID = root.getUniqueId();
        playAnimation("idle");
    }

    public void killRig(){
        AnimationCommands.removeRig(rigUUID, entityID);
        //NULLIFY THE VARIABLE HERE STUPID!!!
    }

    public void playAnimation(String animationID){
        if(currentAnimation != null){
            AnimationCommands.stopAnimation(rigUUID, entityID, currentAnimation);
        }
        AnimationCommands.startAnimation(rigUUID, entityID, animationID);
        currentAnimation = animationID;
    }

    public String getCurrentAnimation() {
        return currentAnimation;
    }

    public UUID getRigUUID(){
        return rigUUID;
    }

    //----HELPERS-----

    private void attachToRoot(){
        for(ItemDisplay itemDisplay : spawnLocation.getNearbyEntitiesByType(ItemDisplay.class, 1, 1, 1)){
            if(itemDisplay.getScoreboardTags().contains("aj." + entityID + ".root")){
                this.root = itemDisplay;
                return;
            }
        }
    }




}

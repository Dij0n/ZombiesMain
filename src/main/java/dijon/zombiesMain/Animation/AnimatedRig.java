package dijon.zombiesMain.Animation;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.ItemDisplay;
import org.jetbrains.annotations.ApiStatus;

import java.util.UUID;

public class AnimatedRig {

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

    public Location getLocation(){
        return root.getLocation();
    }

    //----HELPERS-----

    private void attachToRoot(){
        for(ItemDisplay itemDisplay : spawnLocation.getNearbyEntitiesByType(ItemDisplay.class, 2, 2, 2)){
            if(itemDisplay.getScoreboardTags().contains("aj." + entityID + ".root")){
                this.root = itemDisplay;
                return;
            }
        }
    }




}

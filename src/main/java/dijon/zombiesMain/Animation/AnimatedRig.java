package dijon.zombiesMain.Animation;

import dijon.zombiesMain.Entities.Templates.CustomEntity;
import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;
import dijon.zombiesMain.Items.CustomItems.Templates.CustomItem;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.UUID;

public class AnimatedRig {

    public ItemDisplay root;
    public Location spawnLocation;
    public String entityID;
    public UUID rigUUID;

    String currentAnimation = null;

    public AnimatedRig(Location spawnLocation, String entityID){
        this.entityID = entityID;
        this.spawnLocation = spawnLocation;

        AnimationCommands.summonRig(spawnLocation, entityID);

        attachToRoot();
        this.rigUUID = root.getUniqueId();
        playAnimation("idle");
    }

    public AnimatedRig(Location spawnLocation, CustomItem customItem){
        this.entityID = customItem.getItemID();
        this.spawnLocation = spawnLocation;

        if(customItem instanceof Recolor recolor){
            AnimationCommands.summonRig(spawnLocation, recolor.getParentID());
            this.entityID = recolor.getParentID();
            attachToRoot();
            changeToRecolor(recolor);
        }else{
            AnimationCommands.summonRig(spawnLocation, entityID);
            attachToRoot();
        }


        this.rigUUID = root.getUniqueId();
        playAnimation("idle");
    }

    public AnimatedRig(Location spawnLocation, CustomEntity customEntity){
        this.entityID = customEntity.getEntityID();
        this.spawnLocation = spawnLocation;

        if(customEntity instanceof Recolor recolor){
            AnimationCommands.summonRig(spawnLocation, recolor.getParentID());
            this.entityID = recolor.getParentID();
            attachToRoot();
            changeToRecolor(recolor);
        }else{
            AnimationCommands.summonRig(spawnLocation, entityID);
            attachToRoot();
        }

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

    private void changeToRecolor(Recolor recolor){
        for(Entity e : root.getPassengers()){
            if(e instanceof ItemDisplay itemDisplay){

                String key = itemDisplay.getItemStack().getItemMeta().getItemModel().getKey().replace(recolor.getParentID(), recolor.getRecolorID());

                ItemStack itemStack = itemDisplay.getItemStack();
                ItemMeta meta = itemStack.getItemMeta();
                meta.setItemModel(new NamespacedKey("animated_java", key));
                itemStack.setItemMeta(meta);
                itemDisplay.setItemStack(itemStack);
            }
        }
    }




}

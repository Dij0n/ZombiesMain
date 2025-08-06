package dijon.zombiesMain.Animation.AnimatedRigExtensions;

import dijon.zombiesMain.Animation.AnimationCommands;
import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Entities.Templates.CustomEntity;
import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;
import dijon.zombiesMain.Items.CustomItems.Templates.CustomItem;
import org.bukkit.*;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.UUID;

public class AnimatedRig {

    public ItemDisplay root;
    public Location spawnLocation;
    public String entityID;
    public UUID rigUUID;

    String currentAnimation = null;

    public AnimatedRig(Location spawnLocation, String entityID){
        this.entityID = entityID;
        this.spawnLocation = spawnLocation.clone();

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

        root.getPersistentDataContainer().set(Keys.AJ_ROOT, PersistentDataType.BOOLEAN, true);

        this.rigUUID = root.getUniqueId();
        playAnimation("idle");
    }

    public AnimatedRig(Location spawnLocation, CustomEntity<?> customEntity){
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
        playAnimation(animationID, true);
    }

    public void playAnimation(String animationID, boolean overrideSelf){
        if(currentAnimation == null){
            AnimationCommands.startAnimation(rigUUID, entityID, animationID);
            currentAnimation = animationID;
        }

        if(currentAnimation.equals(animationID) && !overrideSelf) return;

        AnimationCommands.stopAnimation(rigUUID, entityID, currentAnimation);
        AnimationCommands.startAnimation(rigUUID, entityID, animationID);
        currentAnimation = animationID;
    }

    public String getCurrentAnimation() {
        return currentAnimation;
    }

    public UUID getRigUUID(){
        return rigUUID;
    }

    public ItemDisplay getRoot(){
        return root;
    }

    public Location getLocation(){
        return root.getLocation();
    }

    //----HELPERS-----

    public void dyeRig(Color color){
        for(Entity e : root.getPassengers()){
            if(e instanceof ItemDisplay itemDisplay){
                ItemStack itemStack = itemDisplay.getItemStack();
                if(!itemDisplay.getItemStack().hasItemMeta()) continue;
                ItemMeta meta = itemDisplay.getItemStack().getItemMeta();
                if(meta instanceof LeatherArmorMeta leatherArmorMeta){
                    leatherArmorMeta.setColor(color);
                    itemStack.setItemMeta(leatherArmorMeta);
                    itemDisplay.setItemStack(itemStack);
                }
            }
        }
    }

    private void attachToRoot(){
        for(ItemDisplay itemDisplay : spawnLocation.getNearbyEntitiesByType(ItemDisplay.class, 2, 2, 2)){
            if(itemDisplay.getScoreboardTags().contains("aj." + entityID + ".root")){
                this.root = itemDisplay;
                dyeRig(Color.WHITE);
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

    public void rotateRig(float yaw, float pitch){
        root.setRotation(yaw, pitch);
        for(Entity e : root.getPassengers()){
            if(e instanceof ItemDisplay itemDisplay){
                itemDisplay.setRotation(yaw, pitch);
            }
        }
    }

    public float getRigRotation(){
        return root.getYaw();
    }




}

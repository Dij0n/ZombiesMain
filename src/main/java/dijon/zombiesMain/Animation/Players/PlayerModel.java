package dijon.zombiesMain.Animation.Players;

import dijon.zombiesMain.Animation.AnimatedRigExtensions.AnimatedRig;
import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Other.IDHelper;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;
import java.util.Set;

public class PlayerModel {

    AnimatedRig legs;
    AnimatedRig torso;
    AnimatedRig head;
    ItemStack skull;
    Player player;

    Set<String> forceYawLegs = Set.of("");
    Set<String> forceYawTorso = Set.of("");
    Set<String> forceYawHead = Set.of("idle");

    private float simBodyYaw;

    public PlayerModel(Player player){
        this.player = player;
        legs = new AnimatedRig(player.getLocation(), IDHelper.LEGS);
        torso = new AnimatedRig(player.getLocation(), IDHelper.TORSO);
        head = new AnimatedRig(player.getLocation(), IDHelper.HEAD);

        legs.getRoot().getPersistentDataContainer().set(Keys.AJ_PLAYER_MODEL, PersistentDataType.BOOLEAN, true);
        torso.getRoot().getPersistentDataContainer().set(Keys.AJ_PLAYER_MODEL, PersistentDataType.BOOLEAN, true);
        head.getRoot().getPersistentDataContainer().set(Keys.AJ_PLAYER_MODEL, PersistentDataType.BOOLEAN, true);

        setSkulls();

        player.addPassenger(legs.getRoot());
        player.addPassenger(torso.getRoot());
        player.addPassenger(head.getRoot());
    }

    public void remove(){
        legs.killRig();
        torso.killRig();
        head.killRig();
    }

    public ItemStack getSkull(NamespacedKey key){
        skull = new ItemStack(Material.PLAYER_HEAD);
        SkullMeta meta = (SkullMeta) skull.getItemMeta();
        meta.setOwningPlayer(player);
        meta.setItemModel(key);
        skull.setItemMeta(meta);
        return skull;
    }

    public void setSkulls(){
        for(Entity entity : legs.getRoot().getPassengers()){
            if(entity instanceof ItemDisplay itemDisplay){
                NamespacedKey key = itemDisplay.getItemStack().getItemMeta().getItemModel();
                itemDisplay.setItemStack(getSkull(key));
            }
        }
        for(Entity entity : torso.getRoot().getPassengers()){
            if(entity instanceof ItemDisplay itemDisplay){
                NamespacedKey key = itemDisplay.getItemStack().getItemMeta().getItemModel();
                itemDisplay.setItemStack(getSkull(key));
            }
        }
        for(Entity entity : head.getRoot().getPassengers()){
            if(entity instanceof ItemDisplay itemDisplay){
                NamespacedKey key = itemDisplay.getItemStack().getItemMeta().getItemModel();
                itemDisplay.setItemStack(getSkull(key));
            }
        }
    }

    public void playLegsAnimation(String animation){
        legs.playAnimation(animation);
    }

    public void playTorsoAnimation(String animation){
        torso.playAnimation(animation);
    }

    public void playHeadAnimation(String animation){
        head.playAnimation(animation);
    }

    //EPIC AWESOME ROTATIONS

    public void orient() {
        updateSimYaw(player);
        orientLegs();
        orientTorso();
        orientHead();
    }

    private void orientLegs(){
        if(forceYawLegs.contains(legs.getCurrentAnimation())){
            legs.getRoot().setRotation(player.getYaw(), 0);
        }else{
            legs.getRoot().setRotation(simBodyYaw, 0);
        }
    }

    private void orientTorso(){
        if(forceYawTorso.contains(torso.getCurrentAnimation())){
            torso.getRoot().setRotation(player.getYaw(), 0);
        }else{
            torso.getRoot().setRotation(simBodyYaw, 0);
        }
    }

    private void orientHead(){

        if(forceYawHead.contains(head.getCurrentAnimation())){
            head.getRoot().setRotation(player.getYaw(), 0);
        }else{
            head.getRoot().setRotation(simBodyYaw, 0);
        }
    }

    private void updateSimYaw(Player owner){

        float currentNormal = fullDegree(owner.getYaw());
        float simNormal = fullDegree(simBodyYaw);

        float rawDiff = currentNormal - simNormal;
        float diff = ((rawDiff % 360) + 540) % 360 - 180;

        if(Math.abs(owner.getForwardsMovement()) > 0){
            float angleDiff = ((((currentNormal - simNormal) % 360) + 540) % 360) - 180;
            simNormal += (angleDiff);

        }
        if(Math.abs(owner.getSidewaysMovement()) > 0){
            float forwardComponent = owner.getForwardsMovement() < 0 ? -1 : 1;
            float target = currentNormal + (-50 * owner.getSidewaysMovement() * forwardComponent);
            float angleDiff = ((((target - simNormal) % 360) + 540) % 360) - 180;
            simNormal += (angleDiff);
        }
        simNormal = simNormal % 360;

        //Return to bounds of player
        if(Math.abs(diff) > 50){
            if(diff > 0){
                simNormal += (diff - 50);
            }else{
                simNormal += (diff + 50);
            }
            simNormal = simNormal % 360;
        }

        simBodyYaw = normalDegree(simNormal);

    }

    private float fullDegree(float yaw){
        if(yaw >= 0) return yaw;
        return yaw + 360;
    }

    private float normalDegree(float yaw){
        if(yaw >= 0 && yaw < 180) return yaw;
        return yaw - 360;
    }



}

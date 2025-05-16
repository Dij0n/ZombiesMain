package dijon.zombiesMain.Animation.AnimatedRigExtensions;

import dijon.zombiesMain.Animation.AnimatedRig;
import dijon.zombiesMain.Animation.AnimationCommands;
import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Entities.Templates.CustomEntity;
import dijon.zombiesMain.Entities.Templates.CustomMob;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.*;
import org.bukkit.persistence.PersistentDataType;

public class AnimatedMobRig extends AnimatedRig {

    LivingEntity mob;
    CustomEntity customEntity;

    public AnimatedMobRig(Location spawnLocation, CustomMob customMob) {
        super(spawnLocation, customMob);
        this.customEntity = customMob;
        this.mob = (LivingEntity) spawnLocation.getWorld().spawnEntity(spawnLocation, customMob.getEntityType());
        this.mob.addPassenger(this.root);
        this.mob.setInvisible(true);
        this.mob.getPersistentDataContainer().set(Keys.CUSTOM_ENTITY_MOB.key(), PersistentDataType.STRING, customEntity.getEntityUUID().toString());
    }

    @Override
    public void killRig(){
        AnimationCommands.removeRig(rigUUID, entityID);
        mob.remove();
    }

    public CustomEntity getCustomEntity() {
        return customEntity;
    }

    public LivingEntity getMob() {
        return mob;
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

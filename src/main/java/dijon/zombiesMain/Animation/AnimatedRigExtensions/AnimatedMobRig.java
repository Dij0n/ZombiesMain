package dijon.zombiesMain.Animation.AnimatedRigExtensions;

import dijon.zombiesMain.Animation.AnimatedRig;
import dijon.zombiesMain.Animation.AnimationCommands;
import dijon.zombiesMain.Entities.Templates.CustomEntity;
import dijon.zombiesMain.Entities.Templates.CustomMob;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;

public class AnimatedMobRig extends AnimatedRig {

    LivingEntity mob;
    CustomEntity customEntity;

    public AnimatedMobRig(Location spawnLocation, CustomMob customMob) {
        super(spawnLocation, customMob);
        this.customEntity = customMob;
        this.mob = (LivingEntity) spawnLocation.getWorld().spawnEntity(spawnLocation, customMob.getEntityType());
        this.mob.addPassenger(this.root);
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
}

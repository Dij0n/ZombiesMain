package dijon.zombiesMain.Animation.AnimatedRigExtensions;

import dijon.zombiesMain.Animation.AnimatedRig;
import dijon.zombiesMain.Animation.AnimationCommands;
import dijon.zombiesMain.Entities.Templates.CustomEntity;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;

public class AnimatedMobRig extends AnimatedRig {

    LivingEntity mob;

    public AnimatedMobRig(Location spawnLocation, CustomEntity customEntity) {
        super(spawnLocation, customEntity);
        mob = (LivingEntity) spawnLocation.getWorld().spawnEntity(spawnLocation, EntityType.PIG);
        mob.addPassenger(this.root);
    }

    @Override
    public void killRig(){
        AnimationCommands.removeRig(rigUUID, entityID);
        mob.remove();
    }

}

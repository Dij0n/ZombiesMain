package dijon.zombiesMain.Animation;

import dijon.zombiesMain.Entities.Templates.CustomEntity;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Pig;

public class AnimatedMobRig extends AnimatedRig{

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

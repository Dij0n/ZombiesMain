package dijon.zombiesMain.Entities.Templates;

import dijon.zombiesMain.Animation.AnimatedRigExtensions.AnimatedMobRig;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;

public abstract class CustomMob<AnimatorType extends EntityAnimator> extends CustomEntity<AnimatedMobRig, AnimatorType>{

    public CustomMob(String entityID) {
        super(entityID);
    }

    @Override
    public AnimatedMobRig createRig(Location location) {
        return new AnimatedMobRig(location, this);
    }

    abstract public EntityType getEntityType();

    public LivingEntity getMob(){
        return getRig().getMob();
    }

    @Override
    public AnimatedMobRig getRig(){
        return rig;
    }

    abstract public void onAttack(EntityDamageByEntityEvent e);
    abstract public void onDamage(EntityDamageEvent e);
    abstract public void onDeath(EntityDeathEvent e);

    abstract public void updateData(); //This is run every tick by CustomEntityRunnable
    abstract public void orient(); //This too

}

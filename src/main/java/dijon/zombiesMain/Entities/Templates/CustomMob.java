package dijon.zombiesMain.Entities.Templates;


import dijon.zombiesMain.Animation.AnimatedRigExtensions.AnimatedRig;
import dijon.zombiesMain.Data.Keys;
import org.apache.maven.model.License;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.persistence.PersistentDataType;

public abstract class CustomMob<MobType extends LivingEntity, AnimatorType extends EntityAnimator> extends CustomEntity<AnimatorType>{

    MobType mob;

    public CustomMob(String entityID) {
        super(entityID);
    }

    public EntityType getEntityType(){
        return mob.getType();
    }

    public MobType getMob(){
        return mob;
    }

    @Override
    public void summon(Location location) {
        super.summon(location);
        mob = (MobType) location.getWorld().spawnEntity(location, getEntityType());
        mob.addPassenger(getRig().getRoot());
        mob.setInvisible(true);
        mob.getPersistentDataContainer().set(Keys.CUSTOM_ENTITY_MOB, PersistentDataType.STRING, getEntityUUID().toString());
    }

    @Override
    public void removeRig() {
        super.removeRig();
        if(mob == null) return;
        if(mob.isDead()) return;
        mob.remove();
    }

    abstract public void onAttack(EntityDamageByEntityEvent e);
    abstract public void onDamage(EntityDamageEvent e);
    abstract public void onDeath(EntityDeathEvent e);

    abstract public void updateData(); //This is run every tick by CustomEntityRunnable
    abstract public void orient(); //This too

}

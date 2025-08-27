package dijon.zombiesMain.Entities.Templates;


import dijon.zombiesMain.Animation.AnimatedRigExtensions.AnimatedRig;
import dijon.zombiesMain.Data.Keys;
import org.apache.maven.model.License;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Zombie;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.persistence.PersistentDataType;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public abstract class CustomMob<MobType extends LivingEntity, AnimatorType extends EntityAnimator> extends CustomEntity<AnimatorType>{

    MobType mob;
    EntityType entityType;

    public CustomMob(String entityID) {
        super(entityID);
        this.entityType = resolveEntityTypeFromGeneric();
    }

    public EntityType getEntityType(){
        return entityType;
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


    @SuppressWarnings("unchecked")
    private EntityType resolveEntityTypeFromGeneric() {
        Type genericSuperclass = getClass().getGenericSuperclass();

        if (genericSuperclass instanceof ParameterizedType paramType) {
            Type[] actualTypeArguments = paramType.getActualTypeArguments();

            if (actualTypeArguments.length > 0) {
                Class<? extends LivingEntity> mobClass = (Class<? extends LivingEntity>) actualTypeArguments[0];
                return getEntityTypeFromClass(mobClass);
            }
        }

        throw new IllegalStateException("Could not resolve MobType from generic parameters for " + getClass().getName());
    }

    private EntityType getEntityTypeFromClass(Class<? extends LivingEntity> entityClass) {
        for (EntityType type : EntityType.values()) {
            if (type.getEntityClass() != null && type.getEntityClass().equals(entityClass)) {
                return type;
            }
        }

        throw new IllegalArgumentException("No EntityType found for class: " + entityClass.getName());
    }

}

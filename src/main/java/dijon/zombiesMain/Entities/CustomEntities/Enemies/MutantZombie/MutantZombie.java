package dijon.zombiesMain.Entities.CustomEntities.Enemies.MutantZombie;

import dijon.zombiesMain.Animation.AnimatedRigExtensions.AnimatedMobRig;
import dijon.zombiesMain.Entities.CustomEntities.Enemies.Zombie.Effects.ZombieSpawnEffect;
import dijon.zombiesMain.Entities.CustomEntities.Enemies.Zombie.ZombieState;
import dijon.zombiesMain.Entities.EntityManager;
import dijon.zombiesMain.Entities.Templates.CustomMob;
import dijon.zombiesMain.Other.ScheduleHelper;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Husk;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

public class MutantZombie extends CustomMob<MutantZombieAnimator> {

    MutantZombieAnimator animator;

    public MutantZombie() {
        super("mutant_zombie");
    }

    @Override
    public void summon(Location location){
        rig = new AnimatedMobRig(location, this);
        Husk zombie = (Husk) getMob();
        zombie.setAdult();

        getAnimator().startSpawn();
    }

    @Override
    public EntityType getEntityType() {
        return EntityType.HUSK;
    }

    @Override
    public void onAttack(EntityDamageByEntityEvent e) {

    }

    @Override
    public void onDamage(EntityDamageEvent e){
        getAnimator().startDamage();
    }

    @Override
    public void updateData() {
        LivingEntity entity = this.getMob();

        getAnimator().update();

        if(entity.getForwardsMovement() > 0){
            getAnimator().startMove();
        }else{
            getAnimator().startIdle();
        }
    }

    @Override
    public void onDeath(EntityDeathEvent e) {
        EntityManager.removeCustomEntity(this);
    }

    @Override
    public void orient() {
        float target = normalizeBodyYaw(getMob().getBodyYaw());
        float current = getRig().getRigRotation();
        float diff = target - current;
        float set = current + (diff * 0.3f);

        if(Math.abs(diff) > 10) set = target;

        getRig().rotateRig(set, 0);
    }

    @Override
    public MutantZombieAnimator createAnimator() {
        return new MutantZombieAnimator(this, rig);
    }

    @Override
    public MutantZombieAnimator getAnimator() {
        animator.setRigReference(rig);
        return animator;
    }

    private float normalizeBodyYaw(float yaw) {
        if(yaw >= 0 && yaw < 180) return yaw;

        return yaw - 360;
    }
}

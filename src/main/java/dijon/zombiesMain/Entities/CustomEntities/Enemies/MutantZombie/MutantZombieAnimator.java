package dijon.zombiesMain.Entities.CustomEntities.Enemies.MutantZombie;

import dijon.zombiesMain.Animation.AnimatedRigExtensions.AnimatedRig;
import dijon.zombiesMain.Entities.CustomEntities.Enemies.Zombie.ZombieState;
import dijon.zombiesMain.Entities.Templates.EntityAnimator;
import org.bukkit.Color;

public class MutantZombieAnimator extends EntityAnimator {

    MutantZombie zombie;

    public static final int DAMAGE_COOLDOWN = 10;
    int attackTimer = 0;
    int damageTimer = 0;

    public MutantZombieAnimator(MutantZombie zombie, AnimatedRig rig) {
        super(rig);
        this.zombie = zombie;
    }

    public void update(){
        if(attackTimer > 0) attackTimer--;
        if(damageTimer > 0){
            damageTimer--;
            rigReference.dyeRig(getDamageColor(damageTimer, DAMAGE_COOLDOWN));
        }
    }

    public void startIdle(){
        if(attackTimer > 0) return;
        playTypeAnimation("idle");
    }

    public void startMove(){
        if(attackTimer > 0) return;
        playTypeAnimation("walk");
    }

    public void startSpawn(){
        rigReference.playAnimation("spawn");
    }


    public void startDamage(){
        damageTimer = DAMAGE_COOLDOWN;
    }






    private void playTypeAnimation(String anim){
        rigReference.playAnimation(anim + "" , false);
    }

    private Color getDamageColor(double progress, double max) {
        progress = Math.max(0, Math.min(progress, max));

        double factor = (max == 0) ? 0.0 : progress / max;

        int red = 255;

        int green = (int)(255 * (1.0 - factor));
        int blue = (int)(255 * (1.0 - factor));

        return Color.fromRGB(red, green, blue);
    }

}

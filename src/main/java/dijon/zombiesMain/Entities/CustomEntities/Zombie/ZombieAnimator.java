package dijon.zombiesMain.Entities.CustomEntities.Zombie;

import dijon.zombiesMain.Animation.AnimatedRig;
import dijon.zombiesMain.Entities.Templates.EntityAnimator;
import dijon.zombiesMain.Other.ScheduleHelper;
import org.bukkit.Bukkit;
import org.bukkit.Color;

import java.util.Random;

public class ZombieAnimator extends EntityAnimator {

    int randomType;
    double randomSpeed;
    Zombie zombie;

    public static final int ATTACK_COOLDOWN = 10;
    public static final int DAMAGE_COOLDOWN = 10;
    int attackTimer = 0;
    int damageTimer = 0;

    public ZombieAnimator(Zombie zombie, AnimatedRig rig, int randomType, double randomSpeed) {
        super(rig);
        this.randomType = randomType;
        this.randomSpeed = randomSpeed;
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
        zombie.setState(ZombieState.IDLE);
    }

    public void startMove(){
        if(attackTimer > 0) return;
        if(randomSpeed > 0.5){
            playTypeAnimation("run");
            zombie.setState(ZombieState.RUN);
        }else{
            playTypeAnimation("walk");
            zombie.setState(ZombieState.WALK);
        }
    }

    public void startAttack(){
        playTypeAnimation("attack");
        zombie.setState(ZombieState.ATTACK);
        attackTimer = ATTACK_COOLDOWN;
    }

    public void startSpawn(){
        rigReference.playAnimation("spawn1");

    }

    public void startDeath(){
        rigReference.playAnimation("die1");
        damageTimer = DAMAGE_COOLDOWN;
    }

    public void startDamage(){
        damageTimer = DAMAGE_COOLDOWN;
    }






    private void playTypeAnimation(String anim){
        rigReference.playAnimation(anim + "" + randomType, false);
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

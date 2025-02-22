package dijon.zombiesMain.Entities.CustomEntities;

import dijon.zombiesMain.Animation.AnimatedRig;
import dijon.zombiesMain.Entities.EntityManager;
import dijon.zombiesMain.Entities.StaticModels.RawColt;
import dijon.zombiesMain.Entities.StaticModels.Templates.GunStaticModel;
import dijon.zombiesMain.Entities.StaticModels.Templates.StaticModel;
import dijon.zombiesMain.Entities.Templates.CustomEntity;
import dijon.zombiesMain.Entities.Templates.EntityAnimator;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.*;

public class MysteryBoxAnimator extends EntityAnimator {

    final int OPENING_TIME = 18;
    final int IDLE_TIME = 200;
    final int CLOSING_TIME = 15;

    boolean rollingOver = false;

    GunStaticModel gunDisplay = new RawColt();

    BukkitRunnable openingTask;
    BukkitRunnable idleTask;
    BukkitRunnable closeTask;
    BukkitRunnable endTask;

    BukkitRunnable gunRoller;

    public MysteryBoxAnimator(CustomEntity entity, AnimatedRig rig) {
        super(entity, rig, "mysterybox");
    }

    public void fullOpenAnimation(){
        openingTask = openingTask();
        idleTask = idleTask();
        closeTask = closeTask();
        endTask = endingTask();

        openingTask.run();
    }

    private BukkitRunnable openingTask(){
        return new BukkitRunnable() {
            @Override
            public void run() {
                if(entity.isRemoved()) return;
                openAnimation();
                idleTask.runTaskLater(ZombiesMain.instance, OPENING_TIME);
            }
        };
    }
    private BukkitRunnable idleTask(){
        return new BukkitRunnable() {
            @Override
            public void run() {
                if(entity.isRemoved()) return;
                idleOpenAnimation();
                closeTask.runTaskLater(ZombiesMain.instance, IDLE_TIME);
            }
        };
    }
    private BukkitRunnable closeTask(){
        return new BukkitRunnable() {
            @Override
            public void run() {
                if(entity.isRemoved()) return;
                closeAnimation();
                endTask.runTaskLater(ZombiesMain.instance, CLOSING_TIME);
            }
        };
    }
    private BukkitRunnable endingTask(){
        return new BukkitRunnable() {
            @Override
            public void run() {
                if(entity.isRemoved()) return;
                EntityManager.removeCustomEntity(entity);
            }
        };
    }

    public void idleAnimation(){
        rigReference.playAnimation("idle");
    }

    public void openAnimation(){
        rigReference.playAnimation("open");
    }

    public void idleOpenAnimation(){
        rigReference.playAnimation("idleopen");
        gunDisplay.summon(entity.getLocation());
        gunRoller = gunRoller(gunDisplay);
        gunRoller.runTaskTimer(ZombiesMain.instance, 0, 1);
    }

    public void closeAnimation(){
        rigReference.playAnimation("close");
        rollingOver = false;
        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{
            gunDisplay.remove();
        }, 10);

    }

    private BukkitRunnable gunRoller(GunStaticModel gunDisplay){
        gunDisplay.transform(0, 0.75f, 0);
        return new BukkitRunnable() {
            int i = 0;
            double freq = 1;
            @Override
            public void run() {
                i++;
                if(i < IDLE_TIME - 100){
                    if(i % freq < 1){
                        gunDisplay.setInterpolation(0);
                        gunDisplay.applyModel(getRandomGunModel(gunDisplay.getUpdatedModel().getKey()));
                        freq *= 1.15;
                        //if(freq >= 10) freq = 10;
                    }else{
                        gunDisplay.setInterpolation();
                        gunDisplay.transform(0, 0.2/i, 0);
                    }
                }
                if(i >= IDLE_TIME - 100){
                    gunDisplay.setInterpolation();
                    gunDisplay.transform(0, -Math.cos((double) i / 8) / 100, 0);
                    rollingOver = true;
                }
                if(i >= IDLE_TIME){
                    cancel();
                }
            }
        };
    }

    public void earlyCancel(){
        closeTask.cancel();
        gunRoller.cancel();
        rollingOver = false;
        gunDisplay.remove();
        closeTask.run();
    }

    public GunStaticModel getRandomGunModel(NamespacedKey key) {
        Random generator = new Random();
        Object[] values = EntityManager.getAllGunStaticModels().toArray();

        GunStaticModel result = (GunStaticModel) values[generator.nextInt(values.length)];
        while(result.getKey().equals(key)){
            result = (GunStaticModel) values[generator.nextInt(values.length)];
        }
        return result;
    }


    public boolean isRollingOver(){
        return rollingOver;
    }

    public GunStaticModel getRollingGunDisplay(){
        return gunDisplay;
    }

}

package dijon.zombiesMain.Entities.CustomEntities;

import dijon.zombiesMain.Animation.AnimatedRig;
import dijon.zombiesMain.Entities.EntityManager;
import dijon.zombiesMain.Entities.StaticModels.RawColt;
import dijon.zombiesMain.Entities.StaticModels.StaticModel;
import dijon.zombiesMain.Entities.Templates.CustomEntity;
import dijon.zombiesMain.Entities.Templates.EntityAnimator;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.*;

public class MysteryBoxAnimator extends EntityAnimator {

    final int OPENING_TIME = 18;
    final int IDLE_TIME = 100;
    final int CLOSING_TIME = 15;

    StaticModel gunDisplay = new RawColt();

    public MysteryBoxAnimator(CustomEntity entity, AnimatedRig rig) {
        super(entity, rig, "mysterybox");
    }

    public void fullOpenAnimation(){

        if(!rigReference.getCurrentAnimation().equals("idle")) return;

        openAnimation();
        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{ //This is bad. We have to find a better system to do concurrent animations
            idleOpenAnimation();
            Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{
                closeAnimation();
                Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{
                    EntityManager.removeCustomEntity(entity);
                }, CLOSING_TIME);
            }, IDLE_TIME);
        }, OPENING_TIME);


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
        BukkitRunnable roller = gunRoller(gunDisplay);
        roller.runTaskTimer(ZombiesMain.instance, 0, 1);
    }

    public void closeAnimation(){
        rigReference.playAnimation("close");
        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{
            gunDisplay.remove();
        }, 10);

    }

    private BukkitRunnable gunRoller(StaticModel gunDisplay){
        gunDisplay.transform(0, 0.75f, 0);
        return new BukkitRunnable() {
            int i = 0;
            double freq = 1;
            @Override
            public void run() {
                i++;
                if(i < IDLE_TIME - 20){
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
                if(i >= IDLE_TIME){
                    cancel();
                }
            }
        };
    }

    public static StaticModel getRandomGunModel(NamespacedKey key) {
        Random generator = new Random();
        Object[] values = EntityManager.getAllStaticModels().values().toArray();

        StaticModel result = (StaticModel) values[generator.nextInt(values.length)];
        while(result.getKey().equals(key)){
            result = (StaticModel) values[generator.nextInt(values.length)];
        }
        return result;
    }

}

package dijon.zombiesMain.Entities;

import dijon.zombiesMain.Entities.Templates.CustomEntity;
import dijon.zombiesMain.Entities.Templates.CustomInteractableEntity;
import dijon.zombiesMain.Entities.Templates.CustomMob;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.entity.Display;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.LivingEntity;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;

public class CustomEntityRunnable extends BukkitRunnable {

    @Override
    public void run() {
        for(CustomEntity<?> customEntity : EntityManager.getAllCustomEntities()){
            if(customEntity instanceof CustomMob<?,?> customMob){
                orientCustomMob(customMob);
                updateCustomMobData(customMob);
            }
        }
    }

    private void orientCustomMob(CustomMob<?,?> customMob){
        customMob.orient();
    }

    private void updateCustomMobData(CustomMob<?,?> customMob){
        customMob.updateData();
    }

}

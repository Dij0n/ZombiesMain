package dijon.zombiesMain.Entities;

import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Entities.StaticModels.*;
import dijon.zombiesMain.Entities.StaticModels.Templates.GunStaticModel;
import dijon.zombiesMain.Entities.StaticModels.Templates.StaticModel;
import dijon.zombiesMain.Entities.Templates.CustomEntity;
import dijon.zombiesMain.Other.ScheduleHelper;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

import java.util.*;

public class EntityManager {

    public static final HashMap<UUID, CustomEntity> activeCustomEntities = new HashMap<>();
    public static final HashMap<String, StaticModel> allStaticModels = new HashMap<>();
    public static final CustomEntityRunnable customEntityRunnable = new CustomEntityRunnable();

    //---------------
    //CUSTOM ENTITIES
    //---------------

    public static void initialize(){
        initializeStaticGunModels();
        customEntityRunnable.runTaskTimer(ZombiesMain.instance, 0, 1);
    }

    public static CustomEntity summonCustomEntity(Location location, Class<? extends CustomEntity> customEntityClass){
        try {
            CustomEntity customEntity = customEntityClass.getDeclaredConstructor().newInstance();
            ScheduleHelper.runLater(()->{
                customEntity.summon(location);
                activeCustomEntities.put(customEntity.getEntityUUID(), customEntity);
            }, 2);
            return customEntity;
        } catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    public static void removeCustomEntity(CustomEntity entity){

        if(activeCustomEntities.containsKey(entity.getEntityUUID())){
            activeCustomEntities.get(entity.getEntityUUID()).removeRig();
        }
        activeCustomEntities.remove(entity.getEntityUUID());

    }

    public static CustomEntity getCustomEntity(UUID uuid){
        return activeCustomEntities.getOrDefault(uuid, null);
    }

    public static Collection<CustomEntity> getAllCustomEntities(){
        return activeCustomEntities.values();
    }

    public static boolean isCustomEntity(Entity e){
        return isCustomInteractableEntity(e) || isCustomMobEntity(e);
    }

    public static boolean isCustomInteractableEntity(Entity e){
        return e.getPersistentDataContainer().has(Keys.CUSTOM_ENTITY_INTERACTION.key());
    }

    public static boolean isCustomMobEntity(Entity e){
        return e.getPersistentDataContainer().has(Keys.CUSTOM_ENTITY_MOB.key());
    }

    public static void killAllCustomEntities(){
        List<CustomEntity> toRemove = new ArrayList<>(activeCustomEntities.values());

        for (CustomEntity entity : toRemove) {
            removeCustomEntity(entity);

        }
    }

    public static void killNearCustomEntities(Location location, int surrounding){

        List<CustomEntity> toRemove = new ArrayList<>();

        for (CustomEntity entity : activeCustomEntities.values()) {
            if (!entity.getLocation().getWorld().equals(location.getWorld())) continue;
            if (entity.getLocation().distance(location) < surrounding) {
                toRemove.add(entity);
            }
        }

        for (CustomEntity entity : toRemove) {
            removeCustomEntity(entity);
        }
    }

    //---------------
    //STATIC ENTITIES
    //---------------

    public static void initializeStaticGunModels(){
        allStaticModels.put("raw_colt", new RawColt());
        allStaticModels.put("raw_ak19", new RawAk19());
        allStaticModels.put("raw_raygun", new RawRaygun());
        allStaticModels.put("raw_m14", new RawM14());
        allStaticModels.put("raw_olympia", new RawOlympia());
    }

    public static StaticModel getNewStaticEntity(String modelID){
        try{
            return allStaticModels.get(modelID).getClass().getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static HashMap<String, StaticModel> getAllStaticModels(){
        return allStaticModels;
    }

    public static List<GunStaticModel> getAllGunStaticModels(){
        List<GunStaticModel> list = new ArrayList<>();
        for(StaticModel model : getAllStaticModels().values()){
            if(model instanceof GunStaticModel gunStaticModel){
                list.add(gunStaticModel);
            }
        }
        return list;
    }





}

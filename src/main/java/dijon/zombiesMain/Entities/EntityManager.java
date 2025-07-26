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

    public static final HashMap<UUID, CustomEntity<?,?>> activeCustomEntities = new HashMap<>();
    public static final HashMap<UUID, StaticModel> activeStaticModels = new HashMap<>();

    public static final HashMap<String, StaticModel> staticModelLibrary = new HashMap<>();

    public static final CustomEntityRunnable customEntityRunnable = new CustomEntityRunnable();

    //---------------
    //CUSTOM ENTITIES
    //---------------

    public static void initialize(){
        initializeStaticGunModels();
        customEntityRunnable.runTaskTimer(ZombiesMain.instance, 0, 1);
    }

    public static <T extends CustomEntity> T summonCustomEntity(Location location, Class<? extends CustomEntity> customEntityClass){
        try {
            CustomEntity<?,?> customEntity = customEntityClass.getDeclaredConstructor().newInstance();
            ScheduleHelper.runLater(()->{
                customEntity.summon(location);
                activeCustomEntities.put(customEntity.getEntityUUID(), customEntity);
            }, 2);
            return (T) customEntity;
        } catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    public static void removeCustomEntity(CustomEntity<?,?> entity){

        if(activeCustomEntities.containsKey(entity.getEntityUUID())){
            activeCustomEntities.get(entity.getEntityUUID()).removeRig();
        }
        activeCustomEntities.remove(entity.getEntityUUID());

    }

    public static CustomEntity<?,?> getCustomEntity(UUID uuid){
        return activeCustomEntities.getOrDefault(uuid, null);
    }

    public static Collection<CustomEntity<?,?>> getAllCustomEntities(){
        return activeCustomEntities.values();
    }

    public static boolean isCustomEntity(Entity e){
        return isCustomInteractableEntity(e) || isCustomMobEntity(e);
    }

    public static boolean isCustomInteractableEntity(Entity e){
        return e.getPersistentDataContainer().has(Keys.CUSTOM_ENTITY_INTERACTION);
    }

    public static boolean isCustomMobEntity(Entity e){
        return e.getPersistentDataContainer().has(Keys.CUSTOM_ENTITY_MOB);
    }

    public static void killAllCustomEntities(){
        List<CustomEntity<?,?>> toRemove = new ArrayList<>(activeCustomEntities.values());

        for (CustomEntity<?,?> entity : toRemove) {
            removeCustomEntity(entity);

        }
    }

    public static void killNearCustomEntities(Location location, int surrounding){

        List<CustomEntity<?,?>> toRemove = new ArrayList<>();

        for (CustomEntity<?,?> entity : activeCustomEntities.values()) {
            if (!entity.getLocation().getWorld().equals(location.getWorld())) continue;
            if (entity.getLocation().distance(location) < surrounding) {
                toRemove.add(entity);
            }
        }

        for (CustomEntity<?,?> entity : toRemove) {
            removeCustomEntity(entity);
        }
    }

    //---------------
    //STATIC ENTITIES
    //---------------

    public static void initializeStaticGunModels(){
        staticModelLibrary.put("raw_colt", new RawColt());
        staticModelLibrary.put("raw_ak19", new RawAk19());
        staticModelLibrary.put("raw_raygun", new RawRaygun());
        staticModelLibrary.put("raw_m14", new RawM14());
        staticModelLibrary.put("raw_olympia", new RawOlympia());
    }


    public static <T extends StaticModel> T summonStaticModel(Location location, Class<? extends StaticModel> staticModelClass){
        try {
            StaticModel staticModel = staticModelClass.getDeclaredConstructor().newInstance();
            staticModel.summon(location);
            activeStaticModels.put(staticModel.getEntityUUID(), staticModel);
            return (T) staticModel;
        } catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    public static void removeStaticModel(StaticModel staticModel){
        if(activeStaticModels.containsKey(staticModel.getEntityUUID())){
            activeStaticModels.get(staticModel.getEntityUUID()).remove();
        }
        activeStaticModels.remove(staticModel.getEntityUUID());
    }

    public static HashMap<String, StaticModel> getStaticModelLibrary(){
        return staticModelLibrary;
    }

    public static void killAllStaticModels(){
        List<StaticModel> toRemove = new ArrayList<>(activeStaticModels.values());

        for (StaticModel entity : toRemove) {
            removeStaticModel(entity);
        }
    }

    public static List<GunStaticModel> getAllGunStaticModels(){
        List<GunStaticModel> list = new ArrayList<>();
        for(StaticModel model : getStaticModelLibrary().values()){
            if(model instanceof GunStaticModel gunStaticModel){
                list.add(gunStaticModel);
            }
        }
        return list;
    }





}

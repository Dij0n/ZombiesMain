package dijon.zombiesMain.Entities;

import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Entities.StaticModels.RawAk19;
import dijon.zombiesMain.Entities.StaticModels.RawColt;
import dijon.zombiesMain.Entities.StaticModels.RawRaygun;
import dijon.zombiesMain.Entities.StaticModels.StaticModel;
import dijon.zombiesMain.Entities.Templates.CustomEntity;
import dijon.zombiesMain.Items.Guns.Colt;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class EntityManager {

    public static final HashMap<UUID, CustomEntity> activeCustomEntities = new HashMap<>();
    public static final HashMap<String, StaticModel> allStaticModels = new HashMap<>();

    public static void summonCustomEntity(Location location, CustomEntity customEntity){
        activeCustomEntities.put(customEntity.getEntityUUID(), customEntity);
        customEntity.summon(location);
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

    public static boolean isCustomEntity(Entity e){
        return e.getPersistentDataContainer().has(Keys.CUSTOMENTITY.key());
    }

    //STATIC MODELS

    public static void initializeStaticGunModels(){
        allStaticModels.put("raw_colt", new RawColt());
        allStaticModels.put("raw_ak19", new RawAk19());
        allStaticModels.put("raw_raygun", new RawRaygun());
    }

    public static StaticModel getStaticEntity(String modelID){
        try{
            return allStaticModels.get(modelID).getClass().getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static HashMap<String, StaticModel> getAllStaticModels(){
        return allStaticModels;
    }





}

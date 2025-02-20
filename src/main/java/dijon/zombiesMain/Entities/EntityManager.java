package dijon.zombiesMain.Entities;

import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Entities.Templates.CustomEntity;
import dijon.zombiesMain.Entities.Templates.CustomInteractableEntity;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

import java.util.HashMap;
import java.util.UUID;

public class EntityManager {

    public static final HashMap<UUID, CustomEntity> activeCustomEntities = new HashMap<>();

    public static void summonCustomEntity(Location location, CustomEntity customEntity){
        activeCustomEntities.put(customEntity.getEntityUUID(), customEntity);
        customEntity.summon(location);
    }

    public static void removeCustomEntity(CustomEntity entity){

        //This is redundant, we can just remove the entity itself from the map, but it's good for safety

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



}

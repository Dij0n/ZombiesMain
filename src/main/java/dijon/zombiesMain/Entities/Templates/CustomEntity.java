package dijon.zombiesMain.Entities.Templates;

import dijon.zombiesMain.Animation.AnimatedRig;
import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Entities.EntityManager;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Interaction;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.persistence.PersistentDataType;

import java.util.UUID;

public abstract class CustomEntity {

    String entityID;
    AnimatedRig rig;
    UUID entityUUID;

    public CustomEntity(String entityID){
        this.entityID = entityID;
        this.entityUUID = UUID.randomUUID();
    }

    public void summon(Location location){
        rig = new AnimatedRig(location, entityID);
    }

    public AnimatedRig getRig(){
        return this.rig;
    }

    public UUID getEntityUUID(){
        return entityUUID;
    }

    public void removeRig(){
        rig.killRig();
    }


}

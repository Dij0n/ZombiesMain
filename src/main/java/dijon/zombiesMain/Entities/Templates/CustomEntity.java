package dijon.zombiesMain.Entities.Templates;

import dijon.zombiesMain.Animation.AnimatedRig;
import org.bukkit.Location;

import java.util.UUID;

public abstract class CustomEntity {

    public String entityID;
    public AnimatedRig rig;
    public UUID entityUUID;

    public CustomEntity(String entityID){
        this.entityID = entityID;
        this.entityUUID = UUID.randomUUID();
    }

    public abstract EntityAnimator getAnimator();

    public void summon(Location location){
        rig = new AnimatedRig(location, entityID);
    }

    public UUID getEntityUUID(){
        return entityUUID;
    }

    public void removeRig(){
        rig.killRig();
    }


}

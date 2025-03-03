package dijon.zombiesMain.Entities.Templates;

import dijon.zombiesMain.Animation.AnimatedRig;
import org.bukkit.Bukkit;
import org.bukkit.Location;

import java.util.HashMap;
import java.util.UUID;

public abstract class CustomEntity {

    public HashMap<String, Double> localAnimationMap = new HashMap<>();

    public String entityID;
    public AnimatedRig rig;
    public UUID entityUUID;
    public boolean removed = false;

    public int testInteger = 0;



    public CustomEntity(String entityID){
        this.entityID = entityID;
        this.entityUUID = UUID.randomUUID();
    }

    public abstract EntityAnimator getAnimator();

    public HashMap<String, Double> getAnimationTime(){
        return localAnimationMap;
    }

    public void summon(Location location){
        rig = new AnimatedRig(location, this);
    }

    public UUID getEntityUUID(){
        return entityUUID;
    }
    public String getEntityID(){
        return entityID;
    }

    public void removeRig(){
        removed = true;
        rig.killRig();
    }

    public Location getLocation(){
        return rig.getLocation();
    }

    public boolean isRemoved(){
        return removed;
    }

    public int getTestInteger() {
        return testInteger;
    }

    public void setTestInteger(int testInteger) {
        this.testInteger = testInteger;
    }
}

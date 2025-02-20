package dijon.zombiesMain.Entities.Templates;

import dijon.zombiesMain.Animation.AnimatedRig;
import org.bukkit.Location;

public class EntityAnimator {

    public AnimatedRig rigReference;
    public String entityID;

    public EntityAnimator(AnimatedRig rig, String entityID){
        this.rigReference = rig;
        this.entityID = entityID;
    }

    public void summon(Location location, String entityID){
        rigReference = new AnimatedRig(location, entityID);
    }

    public void killRig(){
        rigReference.killRig();
    }

}

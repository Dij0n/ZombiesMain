package dijon.zombiesMain.Entities.Templates;

import dijon.zombiesMain.Animation.AnimatedRig;
import org.bukkit.Location;

public class EntityAnimator {

    public CustomEntity entity;
    public AnimatedRig rigReference;
    public String entityID;

    public EntityAnimator(CustomEntity entity, AnimatedRig rig, String entityID){
        this.entity = entity;
        this.rigReference = rig;
        this.entityID = entityID;
    }

    public void summon(Location location, String entityID){
        rigReference = new AnimatedRig(location, entityID);
    }

    public void killRig(){
        rigReference.killRig();
    }

    public void setRigReference(AnimatedRig rig){
        this.rigReference = rig;
    }

}

package dijon.zombiesMain.Entities.Templates;

import dijon.zombiesMain.Animation.AnimatedRigExtensions.AnimatedMobRig;
import org.bukkit.Location;

public abstract class CustomMob extends CustomEntity{

    public CustomMob(String entityID) {
        super(entityID);
    }

    @Override
    public void summon(Location location){
        rig = new AnimatedMobRig(location, this);
    }

}

package dijon.zombiesMain.Entities.Templates;

import dijon.zombiesMain.Animation.AnimatedInteractableRig;
import dijon.zombiesMain.Animation.AnimatedMobRig;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerInteractEntityEvent;

public abstract class CustomMob extends CustomEntity{

    public CustomMob(String entityID) {
        super(entityID);
    }

    @Override
    public void summon(Location location){
        rig = new AnimatedMobRig(location, this);
    }

}

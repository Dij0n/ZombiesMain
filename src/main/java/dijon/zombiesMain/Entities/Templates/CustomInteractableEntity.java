package dijon.zombiesMain.Entities.Templates;

import dijon.zombiesMain.Animation.AnimatedInteractableRig;
import dijon.zombiesMain.Animation.AnimatedMobRig;
import dijon.zombiesMain.Animation.AnimatedRig;
import dijon.zombiesMain.Data.Keys;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Interaction;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.persistence.PersistentDataType;

public abstract class CustomInteractableEntity extends CustomEntity{

    public float horiWidth;
    public float vertiWidth;

    public CustomInteractableEntity(String entityID, float horiWidth, float vertiWidth) {
        super(entityID);
        this.horiWidth = horiWidth;
        this.vertiWidth = vertiWidth;
    }

    @Override
    public void summon(Location location){
        rig = new AnimatedInteractableRig(location, this, horiWidth, vertiWidth);
    }

    public abstract void onInteract(PlayerInteractEntityEvent e);
}

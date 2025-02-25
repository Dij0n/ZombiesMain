package dijon.zombiesMain.Entities;

import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Entities.Templates.CustomEntity;
import dijon.zombiesMain.Entities.Templates.CustomInteractableEntity;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.persistence.PersistentDataType;

import java.util.UUID;

public class CustomEntityListener implements Listener {

    public CustomEntityListener(ZombiesMain plugin){
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void interactEntity(PlayerInteractEntityEvent e){

        Entity entity = e.getRightClicked();

        if(EntityManager.isCustomEntity(entity)){
            UUID entityUUID = UUID.fromString(entity.getPersistentDataContainer().get(Keys.CUSTOMENTITY.key(), PersistentDataType.STRING));
            CustomEntity customEntity = EntityManager.getCustomEntity(entityUUID);

            if(customEntity instanceof CustomInteractableEntity interactableEntity){
                interactableEntity.onInteract(e);
            }
        }
    }

}

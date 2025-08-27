package dijon.zombiesMain.Entities;

import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Entities.Templates.CustomEntity;
import dijon.zombiesMain.Entities.Templates.CustomInteractableEntity;
import dijon.zombiesMain.Entities.Templates.CustomMob;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerItemMendEvent;
import org.bukkit.persistence.PersistentDataType;

import java.util.UUID;

public class CustomEntityListener implements Listener {

    public CustomEntityListener(ZombiesMain plugin){
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void interactEntity(PlayerInteractEntityEvent e){

        Entity entity = e.getRightClicked();

        if(EntityManager.isCustomInteractableEntity(entity)){
            UUID entityUUID = UUID.fromString(entity.getPersistentDataContainer().get(Keys.CUSTOM_ENTITY_INTERACTION, PersistentDataType.STRING));
            CustomEntity customEntity = EntityManager.getCustomEntity(entityUUID);

            if(customEntity instanceof CustomInteractableEntity interactableEntity){
                interactableEntity.onInteract(e);
            }
        }
    }

    @EventHandler
    public void attackPlayer(EntityDamageByEntityEvent e){

        Entity damager = e.getDamager();
        Entity victim = e.getEntity();

        if(!(victim instanceof Player)) return;
        if(EntityManager.isCustomMobEntity(damager)) {
            UUID entityUUID = UUID.fromString(damager.getPersistentDataContainer().get(Keys.CUSTOM_ENTITY_MOB, PersistentDataType.STRING));
            CustomEntity customEntity = EntityManager.getCustomEntity(entityUUID);
            if(customEntity instanceof CustomMob customMob){
                customMob.onAttack(e);
            }
        }
    }

    @EventHandler
    public void takeDamage(EntityDamageEvent e){

        Entity victim = e.getEntity();

        if(EntityManager.isCustomMobEntity(victim)) {
            UUID entityUUID = UUID.fromString(victim.getPersistentDataContainer().get(Keys.CUSTOM_ENTITY_MOB, PersistentDataType.STRING));
            CustomEntity customEntity = EntityManager.getCustomEntity(entityUUID);
            if(customEntity instanceof CustomMob customMob){
                customMob.onDamage(e);
            }
        }
    }

    @EventHandler
    public void entityDeath(EntityDeathEvent e){

        Entity entity = e.getEntity();

        if(EntityManager.isCustomMobEntity(entity)) {
            UUID entityUUID = UUID.fromString(entity.getPersistentDataContainer().get(Keys.CUSTOM_ENTITY_MOB, PersistentDataType.STRING));
            CustomEntity customEntity = EntityManager.getCustomEntity(entityUUID);

            if(customEntity instanceof CustomMob customMob){
                customMob.onDeath(e);
            }
        }

    }

}

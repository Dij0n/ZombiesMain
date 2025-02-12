package dijon.zombiesMain.Data.Players;

import dijon.zombiesMain.Animation.AnimationManager;
import dijon.zombiesMain.Data.GameManager;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Transformation;
import org.joml.AxisAngle4f;
import org.joml.Vector3f;

public class PlayerJoinEventHandler implements Listener {

    //This listener is NOT a BasicEventListener as it is global across the entire server

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        GameManager.instance.getPlayerDataManager().registerPlayer(event.getPlayer().getUniqueId());
//        ItemDisplay itemDisplay = (ItemDisplay) event.getPlayer().getWorld().spawnEntity(event.getPlayer().getLocation(), EntityType.ITEM_DISPLAY);
//
//        Transformation transformation = new Transformation(new Vector3f(0,0,0), new AxisAngle4f(0,0,0,0), new Vector3f(1, 1, 1), new AxisAngle4f(0,0,0,0));
//
//        itemDisplay.setItemStack(new ItemStack(Material.PRISMARINE_SHARD));
//        itemDisplay.setVisibleByDefault(true);
//        itemDisplay.setRotation(0, 0);
//        itemDisplay.setTransformation(transformation);
//
//        event.getPlayer().addPassenger(itemDisplay);

    }

    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent e){
        if(GameManager.instance.getPlayerDataManager().getCurrentlyEquipped(e.getPlayer()) == null) return;

        AnimationManager.removeRig(e.getPlayer(), GameManager.instance.getPlayerDataManager().getCurrentlyEquipped(e.getPlayer()));
    }

}

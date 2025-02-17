package dijon.zombiesMain.Items.CustomItems;

import dijon.zombiesMain.Items.CustomItems.Interfaces.Clickable;
import dijon.zombiesMain.Items.CustomItems.Interfaces.Crouchable;
import dijon.zombiesMain.Items.ItemManager;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.inventory.ItemStack;

public class CustomItemListener implements Listener {

    public CustomItemListener(ZombiesMain plugin){
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    


    @EventHandler
    public void detectClick(PlayerInteractEvent e) {

        ItemStack item = e.getPlayer().getInventory().getItemInMainHand();

        if (ItemManager.isCustomItem(item)) {
            CustomItem customItem = ItemManager.getItemByItemStack(item);
            if(customItem instanceof Clickable clickable){
                if(e.getAction().isRightClick()) clickable.onRightClick(e);
                if(e.getAction().isLeftClick()) clickable.onLeftClick(e);
            }
        }
    }

    @EventHandler
    public void detectCrouch(PlayerToggleSneakEvent e) {
        ItemStack item = e.getPlayer().getInventory().getItemInMainHand();
        if (ItemManager.isCustomItem(item)) {
            CustomItem customItem = ItemManager.getItemByItemStack(item);
            if(customItem instanceof Crouchable crouchable){
                if(e.isSneaking()) crouchable.onCrouch(e);
                else crouchable.onUncrouch(e);
            }
        }
    }
}

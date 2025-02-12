package dijon.zombiesMain.Items;

import dijon.zombiesMain.Data.GameManager;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Templates.BasicListener;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class CustomItemListener extends BasicListener {

    public CustomItemListener(ZombiesMain plugin, GameManager gameManager){
        super(plugin, gameManager);
    }

    @EventHandler
    public void detectShoot(PlayerInteractEvent e) {

        if(!e.getAction().isRightClick()) return;


        ItemStack item = e.getPlayer().getInventory().getItemInMainHand();

        Bukkit.getLogger().info("pre");

        if (ItemFactory.isCustomItem(item)) {
            CustomItem customItem = ItemFactory.getItemByItemStack(item);
            Bukkit.getLogger().info(customItem.getID());
            if (customItem instanceof Gun) {
                gameManager.getPlayerDataManager().getCurrentlyEquipped(e.getPlayer()).startOrContinueShooting();
            }
        }
    }
}

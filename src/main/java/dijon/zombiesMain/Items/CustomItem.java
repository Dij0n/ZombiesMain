package dijon.zombiesMain.Items;

import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public abstract class CustomItem {

//    abstract public void onLeftClick(PlayerInteractEvent e);
//    abstract public void onRightClick(PlayerInteractEvent e);
    abstract public ItemStack buildItemStack();
    abstract public String getID();
    public boolean newInstancePreferred = true;

}

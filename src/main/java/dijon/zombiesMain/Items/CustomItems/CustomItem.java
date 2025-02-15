package dijon.zombiesMain.Items.CustomItems;

import org.bukkit.inventory.ItemStack;

public abstract class CustomItem {

    abstract public ItemStack buildItemStack();
    abstract public String getID();
    public boolean newInstancePreferred = false;

}

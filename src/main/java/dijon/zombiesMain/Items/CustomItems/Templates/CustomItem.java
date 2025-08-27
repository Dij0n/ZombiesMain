package dijon.zombiesMain.Items.CustomItems.Templates;

import org.bukkit.inventory.ItemStack;

import java.util.HashMap;

public abstract class CustomItem {

    String itemID;

    public CustomItem(String itemID){
        this.itemID = itemID;
    }

    public String getItemID(){
        return this.itemID;
    }

    abstract public ItemStack buildItemStack();
    public boolean newInstancePreferred = false;

}





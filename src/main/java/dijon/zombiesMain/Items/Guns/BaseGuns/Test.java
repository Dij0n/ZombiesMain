package dijon.zombiesMain.Items.Guns.BaseGuns;

import dijon.zombiesMain.Entities.Templates.CustomEntity;
import dijon.zombiesMain.Entities.Templates.EntityAnimator;
import dijon.zombiesMain.Items.CustomItems.Interfaces.Animated;
import dijon.zombiesMain.Items.CustomItems.Templates.CustomItem;
import dijon.zombiesMain.Items.CustomItems.Templates.HeldItemAnimator;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public abstract class Test extends CustomItem implements Animated {

    public Test(String itemID) {
        super(itemID);
    }

    @Override
    public HeldItemAnimator getAnimator(Player player) {
        return new HeldItemAnimator(this, player);
    }

    @Override
    public ItemStack buildItemStack() {
        return new ItemStack(Material.DIAMOND);
    }
}

package dijon.zombiesMain.Animation.AnimatedRigExtensions;

import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Items.CustomItems.Templates.CustomAnimatedItem;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.entity.Display;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataType;

public class AnimatedHeldRig extends AnimatedRig {

    CustomAnimatedItem customAnimatedItem;

    public AnimatedHeldRig(Player player, CustomAnimatedItem item) {
        super(player.getLocation(), item);
        this.customAnimatedItem = item;

        player.addPassenger(root);

        root.setVisibleByDefault(false);
        player.showEntity(ZombiesMain.instance, root);
        root.setBillboard(Display.Billboard.CENTER);
        root.setViewRange(0.01f);
        root.getPersistentDataContainer().set(Keys.AJ_HELD, PersistentDataType.BOOLEAN, true);

        for(Entity e : root.getPassengers()){
            if(e instanceof ItemDisplay itemDisplay){
                itemDisplay.setVisibleByDefault(false);
                player.showEntity(ZombiesMain.instance, itemDisplay);
                itemDisplay.setBillboard(Display.Billboard.CENTER);
                itemDisplay.setViewRange(0.01f); //THANK YOU ASLEEP!!!!!!
            }
        }
    }

    public CustomAnimatedItem getCustomAnimatedItem() {
        return customAnimatedItem;
    }
}

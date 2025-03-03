package dijon.zombiesMain.Animation;

import dijon.zombiesMain.Items.CustomItems.Templates.CustomItem;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.entity.Display;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;

public class AnimatedHeldRig extends AnimatedRig{
    public AnimatedHeldRig(Player player, CustomItem item) {
        super(player.getLocation(), item);

        player.addPassenger(root);

        root.setVisibleByDefault(false);
        player.showEntity(ZombiesMain.instance, root);
        root.setBillboard(Display.Billboard.CENTER);

        for(Entity e : root.getPassengers()){
            if(e instanceof ItemDisplay itemDisplay){
                itemDisplay.setVisibleByDefault(false);
                player.showEntity(ZombiesMain.instance, itemDisplay);
                itemDisplay.setBillboard(Display.Billboard.CENTER);
            }
        }
    }
}

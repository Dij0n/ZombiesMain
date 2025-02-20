package dijon.zombiesMain.Animation;

import dijon.zombiesMain.Items.CustomItems.CustomItem;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.entity.Display;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;

public class AnimatedHeldRig extends AnimatedRig{
    public AnimatedHeldRig(Player player, CustomItem item) {
        super(player.getLocation(), item.getItemID());

        root.setVisibleByDefault(false);
        player.showEntity(ZombiesMain.instance, root);
        player.addPassenger(root);
        for(Entity e : root.getPassengers()){
            if(e instanceof ItemDisplay itemDisplay){
                itemDisplay.setBillboard(Display.Billboard.CENTER);
            }
        }
    }
}

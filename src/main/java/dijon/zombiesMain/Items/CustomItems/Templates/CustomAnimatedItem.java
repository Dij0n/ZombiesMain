package dijon.zombiesMain.Items.CustomItems.Templates;

import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;

public abstract class CustomAnimatedItem extends CustomItem{

    public HashMap<String, Double> localAnimationMap = new HashMap<>();

    public CustomAnimatedItem(String itemID) {
        super(itemID);
    }

    public abstract HeldItemAnimator getAnimator(Player player);

    public HashMap<String, Double> getAnimationTimes(){
        return localAnimationMap;
    }

    public NamespacedKey getStaticModelPath(){
        return null;
    }



}

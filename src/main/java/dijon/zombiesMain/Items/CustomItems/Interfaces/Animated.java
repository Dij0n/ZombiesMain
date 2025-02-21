package dijon.zombiesMain.Items.CustomItems.Interfaces;

import dijon.zombiesMain.Items.CustomItems.Templates.CustomItem;
import dijon.zombiesMain.Items.CustomItems.Templates.HeldItemAnimator;
import org.bukkit.entity.Player;

import java.util.HashMap;

public interface Animated { //THIS CAN ONLY BE IMPLEMENTED BY CUSTOM ITEMS DON'T BE DUMB!!!!!

    HashMap<String, Double> overallAnimationMap = new HashMap<>();

    HeldItemAnimator getAnimator(Player player);

    default CustomItem getCustomItem(){ //STUPID STUPID METHOD!!!!! I HATE IT!!!!!!
        if(this instanceof CustomItem customItem){
            return customItem;
        }
        return null;
    }

    default HashMap<String, Double> getAnimationTimes(){
        return overallAnimationMap;
    }

}

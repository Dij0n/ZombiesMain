package dijon.zombiesMain.Items.CustomItems.Interfaces;

import dijon.zombiesMain.Items.CustomItems.HeldItemAnimator;
import org.bukkit.entity.Player;

import java.util.HashMap;

public interface Animated {

    HashMap<String, Double> animationMap = new HashMap<>();

    default HashMap<String, Double> getAnimationTimes(){
        return animationMap;
    }

    HeldItemAnimator getAnimator(Player player);

}

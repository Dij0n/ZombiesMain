package dijon.zombiesMain.Items.CustomItems.Interfaces;

import dijon.zombiesMain.Items.CustomItems.Templates.HeldItemAnimator;
import org.bukkit.entity.Player;

import java.util.HashMap;

public interface Animated {

    HashMap<String, Double> getAnimationTimes();

    HeldItemAnimator getAnimator(Player player);

}

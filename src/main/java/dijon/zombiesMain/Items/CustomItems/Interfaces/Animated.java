package dijon.zombiesMain.Items.CustomItems.Interfaces;

import dijon.zombiesMain.Animation.AnimatedHeldRig;
import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Items.CustomItems.CustomItem;
import dijon.zombiesMain.Items.CustomItems.HeldItemAnimator;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.UUID;

public interface Animated {


    HashMap<String, Double> getAnimationTimes();

    HeldItemAnimator getAnimator(Player player);

}

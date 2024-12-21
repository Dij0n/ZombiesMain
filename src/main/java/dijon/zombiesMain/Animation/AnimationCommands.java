package dijon.zombiesMain.Animation;

import org.bukkit.Bukkit;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;

public class AnimationCommands {

    //For your copy/paste pleasure:

    //

    public static void summonRig(Player player, String gun){
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "execute at " + player.getName() + " run function animated_java:" + gun + "/summon {args:{}}");
    }

    public static void removeRig(Player player, String gun){
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), getStarter(player, gun) + "function animated_java:" + gun + "/remove/this {args:{}}");
    }

    public static void startIdle(Player player, String gun){
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), getStarter(player, gun) + "function animated_java:" + gun + "/animations/idle/play");
    }

    public static void stopIdle(Player player, String gun){
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), getStarter(player, gun) + "function animated_java:" + gun + "/animations/idle/stop");
    }

    public static void startShooting(Player player, String gun){
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), getStarter(player, gun) + "function animated_java:" + gun + "/animations/shoot/play");
    }

    public static void stopShooting(Player player, String gun){
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), getStarter(player, gun) + "function animated_java:" + gun + "/animations/shoot/stop");
    }

    public static void startInspecting(Player player, String gun){
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), getStarter(player, gun) + "function animated_java:" + gun + "/animations/inspect/play");
    }

    public static void stopInspecting(Player player, String gun){
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), getStarter(player, gun) + "function animated_java:" + gun + "/animations/inspect/stop");
    }

    public static void startReloading(Player player, String gun){
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), getStarter(player, gun) + "function animated_java:" + gun + "/animations/reload/play");
    }

    public static void stopReloading(Player player, String gun){
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), getStarter(player, gun) + "function animated_java:" + gun + "/animations/reload/stop");
    }



    private static String getStarter(Player player, String gun){
        return "execute at " + player.getName() + " run execute as @e[type=item_display, limit=1, sort=nearest, tag=aj." + gun + ".root, tag=" + player.getUniqueId() + "] run ";
    }

}

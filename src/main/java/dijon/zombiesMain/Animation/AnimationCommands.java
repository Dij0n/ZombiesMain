package dijon.zombiesMain.Animation;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;

import java.util.UUID;

public class AnimationCommands {

    //NEW

    public static void summonRig(Location location, String entityID){
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "execute positioned " + location.getX() + " " + location.getY() + " " + location.getZ() + " rotated " + location.getYaw() + " ~ run function animated_java:" + entityID + "/summon {args:{}}");
    }

    public static void summonRigRecolor(Location location, String entityID, String recolorID){
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "execute positioned " + location.getX() + " " + location.getY() + " " + location.getZ() + " rotated " + location.getYaw() + " ~ run function animated_java:" + entityID + "/summon {args:{}}");
    }

    public static void removeRig(UUID uuid, String entityID){
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), getStarter(uuid) + "function animated_java:" + entityID + "/remove/this {args:{}}");
    }

    public static void startAnimation(UUID uuid, String entityID, String animationID){
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), getStarter(uuid) + "function animated_java:" + entityID + "/animations/" + animationID + "/play");
    }

    public static void stopAnimation(UUID uuid, String entityID, String animationID) {
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), getStarter(uuid) + "function animated_java:" + entityID + "/animations/" + animationID + "/stop");
    }

//    private static String getStarter(Player player, String gun){
//        return "execute at " + player.getName() + " run execute as @e[type=item_display, limit=1, sort=nearest, tag=aj." + gun + ".root, tag=" + player.getUniqueId() + "] run ";
//    }

    private static String getStarter(UUID uuid){
        return "execute as " + uuid.toString() + " run ";
    }

}

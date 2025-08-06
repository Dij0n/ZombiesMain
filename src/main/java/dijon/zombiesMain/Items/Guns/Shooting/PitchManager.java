package dijon.zombiesMain.Items.Guns.Shooting;

import io.papermc.paper.entity.TeleportFlag;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.joml.Vector2d;
import org.joml.Vector2f;

import java.util.*;

public class PitchManager extends BukkitRunnable {

    public static final HashMap<UUID, Vector2f> pitchOffsetMap = new HashMap<>();
    public static final double DAMPEN = 0.75;


    @Override
    public void run() {
        decreasePitches();
        for(Player player : Bukkit.getOnlinePlayers()){
            //player.sendMessage(pitchOffsetMap.values().toString());
        }
    }

    private static void decreasePitches(){
        Set<UUID> toRemove = new HashSet<>();

        for(UUID uuid : pitchOffsetMap.keySet()){
            dampenPitch(uuid, toRemove);
        }

        for(UUID uuid : toRemove){
            pitchOffsetMap.remove(uuid);
        }
    }

    private static void dampenPitch(UUID uuid, Set<UUID> toRemove){
        Player player = Bukkit.getPlayer(uuid);
        if(player == null) return;

        Vector2f offset = pitchOffsetMap.get(uuid);

        float yDamp = (float) (offset.x() * -DAMPEN);
        float pDamp = (float) (offset.y() * -DAMPEN);

        pitchPlayer(player, yDamp, pDamp);

        if(offset.length() < 1){
            toRemove.add(uuid);
        }
    }

    public static void pitchPlayer(Player player, float yaw, float pitch) {
        pitchOffsetMap.putIfAbsent(player.getUniqueId(), new Vector2f(0, 0));

        Vector2f original = vecClone(pitchOffsetMap.get(player.getUniqueId()));
        pitchOffsetMap.get(player.getUniqueId()).add(yaw, pitch);

        Vector2f newVec = vecClone(pitchOffsetMap.get(player.getUniqueId()));
        newVec.sub(original);

        applyPerspectiveChange(player, newVec);

    }

    private static void applyPerspectiveChange(Player player, Vector2f vector2f){

        double x = player.getX();
        double y = player.getY();
        double z = player.getZ();
        float yaw = player.getYaw();
        float pitch = player.getPitch();

        Location newLoc = new Location(player.getWorld(), x, y, z, yaw + vector2f.x(), pitch + vector2f.y());

        player.teleport(new Location(player.getWorld(), x, y, z, yaw + vector2f.x(), pitch + vector2f.y()),
                TeleportFlag.Relative.VELOCITY_ROTATION,
                TeleportFlag.Relative.VELOCITY_X,
                TeleportFlag.Relative.VELOCITY_Y,
                TeleportFlag.Relative.VELOCITY_Z,
                TeleportFlag.EntityState.RETAIN_PASSENGERS);

    }

    private static Vector2f vecClone(Vector2f vector2f){
        return new Vector2f(vector2f.x(), vector2f.y());
    }

}

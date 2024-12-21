package dijon.zombiesMain;

import dijon.zombiesMain.Data.GameManager;
import org.bukkit.Bukkit;
import org.bukkit.Particle;
import org.bukkit.entity.Display;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Transformation;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.concurrent.ConcurrentNavigableMap;

public class TestRunnable extends BukkitRunnable {
    @Override
    public void run() {
        for(Player player : Bukkit.getOnlinePlayers()){

//            if(player.getPassengers().isEmpty()){
//                for(Entity e : player.getNearbyEntities(2, 2, 2)){
//                    if(e instanceof ItemDisplay itemDisplay){
//                        if(itemDisplay.getScoreboardTags().contains("aj.colt.root")){
//                            player.addPassenger(itemDisplay);
//                        }
//                    }
//                }
//            }


            if(player.getPassengers().isEmpty()) continue;
            ItemDisplay itemDisplay = (ItemDisplay) player.getPassengers().getFirst();
            billboard(itemDisplay);

            itemDisplay.setRotation(player.getYaw() - 173, -player.getPitch());

        }
    }

    public void billboard(ItemDisplay root){
        for(Entity e : root.getPassengers()){
            if(e instanceof ItemDisplay itemDisplay){
                itemDisplay.setBillboard(Display.Billboard.CENTER);
            }
        }
    }

    public Quaternionf getGunRotation(Player player){
        Quaternionf yawRotation = new Quaternionf().rotateY((float) -Math.toRadians(player.getYaw() - 90));
        Quaternionf pitchRotation = new Quaternionf().rotateZ((float) Math.toRadians(player.getPitch()));

        return yawRotation.mul(pitchRotation);
    }
}

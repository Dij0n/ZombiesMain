package dijon.zombiesMain;

import dijon.zombiesMain.Data.GameManager;
import org.bukkit.Bukkit;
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

            if(player.getPassengers().isEmpty()){
                for(Entity e : player.getNearbyEntities(2, 2, 2)){
                    if(e instanceof ItemDisplay itemDisplay){
                        if(itemDisplay.getScoreboardTags().contains("aj.colt.root")){
                            player.addPassenger(itemDisplay);
                        }
                    }
                }
            }


            ItemDisplay itemDisplay = (ItemDisplay) player.getPassengers().getFirst();

            player.sendMessage(itemDisplay.getName());

            itemDisplay.setRotation(player.getYaw() - 180, -player.getPitch());

            dropAnimationDown(itemDisplay, player);


//            Transformation transformation = itemDisplay.getTransformation();
//
//            itemDisplay.setInterpolationDuration(0);
//            itemDisplay.setInterpolationDelay(0);
//
//            if(transformation.getTranslation().distance(getGunTranslation(player)) != 0){
//                itemDisplay.setInterpolationDuration(1);
//                itemDisplay.setInterpolationDelay(0);
//                transformation.getTranslation().set(getGunTranslation(player));
//                transformation.getLeftRotation().set(getGunRotation(player));
//                itemDisplay.setTransformation(transformation);
//            }
        }
    }

    public void dropAnimationDown(ItemDisplay root, Player player){
        for(Entity e : root.getPassengers()){
            if(!(e instanceof ItemDisplay itemDisplay)) continue;
            Transformation transformation = itemDisplay.getTransformation();

            itemDisplay.setInterpolationDuration(1);
            itemDisplay.setInterpolationDelay(0);
            transformation.getTranslation().set(getGunTranslation(player));
            itemDisplay.setTransformation(transformation);
        }
    }

    public Quaternionf getGunRotation(Player player){
        Quaternionf yawRotation = new Quaternionf().rotateY((float) -Math.toRadians(player.getYaw() - 90));
        Quaternionf pitchRotation = new Quaternionf().rotateZ((float) Math.toRadians(player.getPitch()));

        return yawRotation.mul(pitchRotation);
    }

    public Vector3f getGunTranslation(Player player){

        Vector horiVector = player.getEyeLocation().getDirection();

        horiVector.setY(0);
        horiVector.rotateAroundAxis(new Vector(0, 1, 0), -Math.PI/2);
        horiVector.normalize();
        horiVector.multiply(0.5);

        Vector vertiVector = horiVector.clone();

        vertiVector.rotateAroundAxis(player.getEyeLocation().getDirection(), Math.PI/2);

        vertiVector.normalize();
        vertiVector.multiply(0.5);

        return player.getEyeLocation().getDirection().add(horiVector.add(vertiVector)).toVector3f();

    }
}

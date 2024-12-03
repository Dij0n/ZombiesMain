package dijon.zombiesMain.Entities;

import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Location;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.entity.TextDisplay;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class PointRunnable extends BukkitRunnable {

    TextDisplay textDisplay;
    ArmorStand marker;
    byte opValue;
    Player p;
    Location randomDirectionLoc;

    public PointRunnable(ZombiesMain plugin, TextDisplay textDisplay, Player p){
        this.textDisplay = textDisplay;
        this.p = p;
        randomDirectionLoc = textDisplay.getLocation().add(getRandomVector().multiply(1.2));

        marker = (ArmorStand) textDisplay.getWorld().spawnEntity(getLerped(textDisplay.getLocation(), randomDirectionLoc), EntityType.ARMOR_STAND);
        marker.setVisible(false);
        marker.setSmall(true);
        marker.setMarker(true);
        marker.getAttribute(Attribute.GENERIC_SCALE).setBaseValue(1);
        marker.addPassenger(textDisplay);

        runTaskTimer(plugin, 0, 1);
    }


    @Override
    public void run() {

        opValue = textDisplay.getTextOpacity();
        opValue -= 10;

        textDisplay.setTextOpacity(opValue);
        marker.removePassenger(textDisplay);
        marker.teleport(getLerped(marker.getLocation(), randomDirectionLoc));
        marker.addPassenger(textDisplay);

        if((opValue & 0xFF) <= 5){
            marker.remove();
            textDisplay.remove();
            cancel();
        }

    }


    public Vector getRandomVector(){
        //---Vector magic to get random launch angle---
        Vector playerDirectionYZeroed = p.getEyeLocation().getDirection().setY(0);
        playerDirectionYZeroed.rotateAroundY(Math.PI/2);
        Vector playerLookPerpAxis = p.getEyeLocation().getDirection().crossProduct(playerDirectionYZeroed);
        double random = Math.random();
        random *= Math.PI/2;
        Vector rotated = playerLookPerpAxis.rotateAroundAxis(p.getEyeLocation().getDirection(), random);
        return rotated.normalize();
        //---Vector magic to get random launch angle---
    }

    public Location getLerped(Location currentLoc, Location finalLoc){
        Location finalCopy = finalLoc.clone();
        Location currentCopy = currentLoc.clone();

        Location curToFinal = finalCopy.subtract(currentCopy);
        curToFinal.multiply(0.3);

        return currentCopy.add(curToFinal);
    }

}
package dijon.zombiesMain.Entities;

import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Location;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.entity.TextDisplay;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Transformation;
import org.bukkit.util.Vector;

public class PointRunnable extends BukkitRunnable {

    TextDisplay textDisplay;
    //ArmorStand marker;
    byte opValue;
    Player p;
    Vector randomDirectionLoc;
    Vector finalTranslation;

    public PointRunnable(ZombiesMain plugin, TextDisplay textDisplay, Player p){
        this.textDisplay = textDisplay;
        this.p = p;
        finalTranslation = getRandomVector().multiply(1.2);

        runTaskTimer(plugin, 0, 1);
    }


    @Override
    public void run() {

        opValue = textDisplay.getTextOpacity();
        opValue -= 10;

        textDisplay.setTextOpacity(opValue);
        textDisplay.setInterpolationDuration(1);
        textDisplay.setInterpolationDelay(0);

        Transformation currentTransform = textDisplay.getTransformation();

        Vector curToFinal = finalTranslation.clone().subtract(Vector.fromJOML(currentTransform.getTranslation()));

        curToFinal.multiply(0.3);

        currentTransform.getTranslation().set(currentTransform.getTranslation().add(curToFinal.toVector3f()));

        textDisplay.setTransformation(currentTransform);

        if((opValue & 0xFF) <= 5){
            textDisplay.remove();
            cancel();
        }

    }


    public Vector getRandomVector(){
        //---Vector magic to get random launch angle---
        Vector line = new Vector(1, 0, 0);
        Vector axis = new Vector(0, 0, 1);

        double random = Math.random() * Math.PI/2;

        line.rotateAroundAxis(axis, random);

        return line;
        //---Vector magic to get random launch angle---
    }

}
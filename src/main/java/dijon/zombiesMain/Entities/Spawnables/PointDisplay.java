package dijon.zombiesMain.Entities.Spawnables;

import dijon.zombiesMain.ZombiesMain;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.entity.Display;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.entity.TextDisplay;
import org.bukkit.util.Transformation;
import org.joml.AxisAngle4f;
import org.joml.Vector3f;

public class PointDisplay {

    Player p;
    String message;
    Location spawnLocation;
    float scale;

    TextDisplay textDisplay;

    public PointDisplay(ZombiesMain plugin, Player p, String message, Location spawnLocation, float scale) {
        this.message = message;
        this.spawnLocation = spawnLocation;
        this.scale = scale;


        textDisplay = (TextDisplay) spawnLocation.getWorld().spawnEntity(spawnLocation, EntityType.TEXT_DISPLAY);
        Transformation transformation = new Transformation(new Vector3f(0,0,0), new AxisAngle4f(0,0,0,0), new Vector3f(scale, scale, scale), new AxisAngle4f(0,0,0,0));

        int teamColor = 0xffff00;

        textDisplay.text(Component.text(message).color(TextColor.color(teamColor)));
        textDisplay.setBackgroundColor(Color.fromARGB(0, 255, 0 , 0));
        textDisplay.setTransformation(transformation);
        textDisplay.setBillboard(Display.Billboard.CENTER);
        textDisplay.setTextOpacity((byte) 255);
        textDisplay.setVisibleByDefault(false);
        textDisplay.setInterpolationDuration(1);
        textDisplay.setInterpolationDelay(0);
        p.showEntity(plugin, textDisplay);
        textDisplay.setShadowed(true);

        new PointRunnable(plugin, textDisplay, p);
    }



}

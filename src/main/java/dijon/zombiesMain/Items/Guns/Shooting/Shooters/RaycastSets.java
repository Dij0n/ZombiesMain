package dijon.zombiesMain.Items.Guns.Shooting.Shooters;

import org.bukkit.Material;

import java.util.HashSet;
import java.util.Set;

public class RaycastSets {

    public static final Set<Material> rayCastIgnored = new HashSet<>();

    public static void initialize(){
        rayCastIgnored.add(Material.SHORT_GRASS);
        rayCastIgnored.add(Material.TALL_GRASS);
        rayCastIgnored.add(Material.LIGHT);
        rayCastIgnored.add(Material.AIR);
    }

}

package dijon.zombiesMain.Animation;

import org.bukkit.SoundCategory;
import org.bukkit.entity.Player;

import java.util.Random;

public class SoundManager {

    public static void playSoundToPlayer(Player p, String sound) {
        p.playSound(p.getLocation(), sound, SoundCategory.PLAYERS, 0.5f, 1);
    }

    public static void playSoundToPlayer(Player p, String sound, float pitchShift) {

        double random = Math.random();
        random *= pitchShift;
        random -= (pitchShift / 2);

        p.playSound(p.getLocation(), sound, SoundCategory.PLAYERS, 0.5f, (float) (1 + random));
    }

    public static void playSoundLocally(Player p, String sound) {
        p.getWorld().playSound(p.getLocation(), sound, SoundCategory.PLAYERS, 0.5f, 1);
    }

    public static void playSoundLocally(Player p, String sound, float pitchShift) {

        double random = Math.random();
        random *= pitchShift;
        random -= (pitchShift / 2);

        p.getWorld().playSound(p.getLocation(), sound, SoundCategory.PLAYERS, 0.5f, (float) (1 + random));
    }


}

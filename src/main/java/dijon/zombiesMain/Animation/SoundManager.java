package dijon.zombiesMain.Animation;

import dijon.zombiesMain.Entities.Templates.CustomEntity;
import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;
import dijon.zombiesMain.Items.CustomItems.Templates.CustomItem;
import org.bukkit.Location;
import org.bukkit.SoundCategory;
import org.bukkit.entity.Player;

import java.util.Random;

public class SoundManager {

    public static void playSoundToPlayer(Player p, String sound, float pitchShift) {

        double random = Math.random();
        random *= pitchShift;
        random -= (pitchShift / 2);

        p.playSound(p.getLocation(), sound, SoundCategory.PLAYERS, 0.5f, (float) (1 + random));
    }

    public static void playSoundLocally(Player p, String sound, float pitchShift) {
        p.getWorld().playSound(p.getLocation(), sound, SoundCategory.PLAYERS, 0.5f, getShiftedPitch(pitchShift));
    }

    public static void playSoundLocally(Location location, CustomItem customItem, String sound, float pitchShift) {
        String soundName;
        if(customItem instanceof Recolor recolor){
            soundName = recolor.getParentID() + sound;
        }else{
            soundName = customItem.getItemID() + sound;
        }

        location.getWorld().playSound(location, soundName, SoundCategory.PLAYERS, 0.5f, getShiftedPitch(pitchShift));
    }

    public static void playSoundLocally(Location location, CustomEntity customEntity, String sound, float pitchShift) {
        String soundName;
        if(customEntity instanceof Recolor recolor){
            soundName = recolor.getParentID() + sound;
        }else{
            soundName = customEntity.getEntityID() + sound;
        }

        location.getWorld().playSound(location, soundName, SoundCategory.PLAYERS, 0.5f, getShiftedPitch(pitchShift));
    }


    private static float getShiftedPitch(float pitchShift){
        double random = Math.random();
        random *= pitchShift;
        random -= (pitchShift / 2);
        return (float) (1 + random);
    }


}

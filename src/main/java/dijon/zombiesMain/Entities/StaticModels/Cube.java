package dijon.zombiesMain.Entities.StaticModels;

import dijon.zombiesMain.Entities.StaticModels.Templates.PhysicsModel;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.scheduler.BukkitRunnable;
import org.joml.Vector3f;

public class Cube extends PhysicsModel {

    public Cube(boolean ex) {
        super("cube");
        translation = new Vector3f(0, 0, 0);
        scale = new Vector3f(1f, 1f, 1f);
        rotation = new Vector3f(0f, 0f, 0f);
        if(ex) explode.runTaskTimer(ZombiesMain.instance, 0, 1);
    }



    public BukkitRunnable explode = new BukkitRunnable() {
        int count = 0;
        @Override
        public void run() {
            count++;
            Vector3f pointer = getPointerPosition();
            Location location = new Location(itemDisplay.getWorld(), pointer.x, pointer.y, pointer.z);
            if(count % 40 == 0){
                itemDisplay.getWorld().playSound(location, Sound.BLOCK_NOTE_BLOCK_XYLOPHONE, 1, 2);
            }
            if(count > 60 && count % 4 == 0){
                itemDisplay.getWorld().playSound(location, Sound.BLOCK_NOTE_BLOCK_XYLOPHONE, 1, 2);
            }
            if(count > 80 && count % 2 == 0){
                itemDisplay.getWorld().playSound(location, Sound.BLOCK_NOTE_BLOCK_XYLOPHONE, 1, 2);
            }
            if(count >= 100){
                itemDisplay.getWorld().createExplosion(location, 5, true);
                remove();
                cancel();
            }
        }
    };
}

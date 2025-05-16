package dijon.zombiesMain.Entities.CustomEntities.Zombie.Effects;

import com.destroystokyo.paper.ParticleBuilder;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.block.Block;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class ZombieSpawnEffect extends BukkitRunnable {

    Block spawnBlock;
    ParticleBuilder ground;
    int count;

    public ZombieSpawnEffect(Location spawnPlace) {
        this.spawnBlock = spawnPlace.getWorld().getBlockAt(spawnPlace);
        runTaskTimer(ZombiesMain.instance, 0, 1);
        ground = new ParticleBuilder(Particle.BLOCK);
        ground.location(spawnPlace.add(new Vector(0, 1, 0)));
        ground.data(spawnBlock.getBlockData());
        ground.count(10);
    }

    @Override
    public void run() {
        ground.spawn();
        if(count > 80){
            cancel();
        }
        count++;
    }
}

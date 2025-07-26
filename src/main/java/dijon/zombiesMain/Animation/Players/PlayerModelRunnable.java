package dijon.zombiesMain.Animation.Players;

import dijon.zombiesMain.Animation.AnimationManager;
import org.bukkit.scheduler.BukkitRunnable;

public class PlayerModelRunnable extends BukkitRunnable {


    @Override
    public void run() {
        for(PlayerModel model : AnimationManager.getAllPlayerModels()){
            model.orient();
        }
    }
}

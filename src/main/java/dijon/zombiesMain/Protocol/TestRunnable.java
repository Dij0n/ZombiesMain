package dijon.zombiesMain.Protocol;

import dijon.zombiesMain.Data.Players.PlayerDataManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Display;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Transformation;
import org.joml.Quaternionf;

public class TestRunnable extends BukkitRunnable {
    @Override
    public void run() {
        for(Player player : Bukkit.getOnlinePlayers()){
            //player.sendMessage(PlayerDataManager.getStatus(player).toString());
        }
    }


}

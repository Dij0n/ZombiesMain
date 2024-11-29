package dijon.zombiesMain;

import dijon.zombiesMain.Data.GameManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class TestRunnable extends BukkitRunnable {
    @Override
    public void run() {
        for(Player player : Bukkit.getOnlinePlayers()){
            Bukkit.getLogger().info("Current Gun: " + GameManager.instance.getPlayerDataManager().getCurrentlyEquipped(player));
            Bukkit.getLogger().info("Current Ammo: " + GameManager.instance.getPlayerDataManager().getCurrentlyEquipped(player).getClipAmmo());
            Bukkit.getLogger().info("Current Reserve: " + GameManager.instance.getPlayerDataManager().getCurrentlyEquipped(player).getReserveAmmo());
        }
    }
}

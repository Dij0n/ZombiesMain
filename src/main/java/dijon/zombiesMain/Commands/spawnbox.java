package dijon.zombiesMain.Commands;

import dijon.zombiesMain.Entities.CustomEntities.MysteryBox.MysteryBox;
import dijon.zombiesMain.Entities.EntityManager;
import dijon.zombiesMain.Entities.StaticModels.RawRaygun;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class spawnbox implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        Player player = (Player) commandSender;

        Location location = player.getLocation();
        location.setYaw(location.getYaw() - 180);

        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{
            EntityManager.summonCustomEntity(location, MysteryBox.class);
        }, 2);



        return true;

    }
}

package dijon.zombiesMain.Commands;

import dijon.zombiesMain.Entities.CustomEntities.MysteryBox;
import dijon.zombiesMain.Entities.EntityManager;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class spawnbox implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        Player player = (Player) commandSender;

        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{
            EntityManager.summonCustomEntity(player.getLocation(), new MysteryBox());
        }, 2);


        return true;

    }
}

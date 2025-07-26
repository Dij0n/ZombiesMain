package dijon.zombiesMain.Commands.zombies;

import dijon.zombiesMain.Entities.CustomEntities.Enemies.Zombie.Zombie;
import dijon.zombiesMain.Entities.EntityManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class spawnzombie implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {

        Player player = (Player) commandSender;

        EntityManager.summonCustomEntity(player.getLocation(), Zombie.class);

        return true;
    }
}







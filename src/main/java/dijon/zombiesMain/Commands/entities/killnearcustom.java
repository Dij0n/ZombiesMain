package dijon.zombiesMain.Commands.entities;

import dijon.zombiesMain.Entities.EntityManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class killnearcustom implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        Player player = (Player) commandSender;
        int surrounding;

        if(strings.length != 1){
            surrounding = 5;
        }else{
            surrounding = Integer.parseInt(strings[0]);
        }

        EntityManager.killNearCustomEntities(player.getLocation(), surrounding);
        return true;
    }
}

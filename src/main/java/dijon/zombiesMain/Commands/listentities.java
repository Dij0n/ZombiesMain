package dijon.zombiesMain.Commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class listentities implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("listentities")) {
            if (sender instanceof Player) {
                Player player = (Player) sender;
                List<Entity> nearbyEntities = player.getNearbyEntities(20, 20, 20); // 20 blocks radius in all axes

                if (nearbyEntities.isEmpty()) {
                    player.sendMessage("No entities found within 20 blocks.");
                } else {
                    player.sendMessage("Entities within 20 blocks:");
                    for (Entity entity : nearbyEntities) {
                        player.sendMessage("- " + entity.getType().toString() + " at " + entity.getLocation().toVector());
                    }
                }
                return true;
            } else {
                sender.sendMessage("This command can only be used by a player.");
                return false;
            }
        }
        return false;
    }
}

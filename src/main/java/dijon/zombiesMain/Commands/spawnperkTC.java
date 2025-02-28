package dijon.zombiesMain.Commands;

import dijon.zombiesMain.Items.ItemManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class spawnperkTC implements TabCompleter {
    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {

        ArrayList<String> completions = new ArrayList<>();

        if (strings.length == 1) {
            completions.add("jug");
            completions.add("speed");
            completions.add("mule");
            completions.add("double");
        }

        return completions;
    }
}

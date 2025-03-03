package dijon.zombiesMain.Commands.givegun;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class givegunTC implements TabCompleter {
    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {

        ArrayList<String> completions = new ArrayList<>();

        if (strings.length == 1) {
            completions.addAll(GunGiveDatabase.gunAndSkinList.keySet());
        }
        if (strings.length == 2) {
            completions.addAll(GunGiveDatabase.gunAndSkinList.getOrDefault(strings[0], new HashSet<>()));
        }

        return completions;
    }
}

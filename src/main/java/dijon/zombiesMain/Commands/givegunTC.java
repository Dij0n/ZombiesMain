package dijon.zombiesMain.Commands;

import dijon.zombiesMain.Shooting.Guns.BaseGuns.BaseGuns;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class givegunTC implements TabCompleter {
    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {

        ArrayList<String> completions = new ArrayList<>();

        if (strings.length == 1) {
            for(BaseGuns baseGun : BaseGuns.getGunList()){
                completions.add(baseGun.getGun().getGunId());
            }
        }

        return completions;
    }
}

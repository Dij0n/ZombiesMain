package dijon.zombiesMain.Commands.testing;

import dijon.zombiesMain.Animation.AnimationManager;
import dijon.zombiesMain.Animation.Players.PlayerModel;
import dijon.zombiesMain.Other.ScheduleHelper;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class playermodel implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {

        Player player = (Player) commandSender;

        if(strings.length > 0){
            if(AnimationManager.getPlayerModel(player) != null){
                AnimationManager.removePlayerModel(player);
            }
            return true;
        }

        ScheduleHelper.runLater(()->{
            PlayerModel model = new PlayerModel(player);
            AnimationManager.setPlayerModel(player, model);
        }, 2);



        return true;
    }


}

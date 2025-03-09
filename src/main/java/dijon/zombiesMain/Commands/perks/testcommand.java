package dijon.zombiesMain.Commands.perks;

import dijon.zombiesMain.Animation.AnimatedMobRig;
import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Entities.CustomEntities.MysteryBox.MysteryBox;
import dijon.zombiesMain.Entities.CustomEntities.PerkMachines.MuleMachine;
import dijon.zombiesMain.Entities.CustomEntities.TestMob;
import dijon.zombiesMain.Entities.EntityManager;
import dijon.zombiesMain.Entities.Templates.EntityAnimator;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class testcommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        Player player = (Player) commandSender;

        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{
            EntityManager.summonCustomEntity(player.getLocation(), TestMob.class);
        }, 2);

        return true;
    }
}

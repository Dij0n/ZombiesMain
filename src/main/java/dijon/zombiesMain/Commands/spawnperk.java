package dijon.zombiesMain.Commands;

import dijon.zombiesMain.Entities.CustomEntities.MysteryBox.MysteryBox;
import dijon.zombiesMain.Entities.CustomEntities.PerkMachines.DoubleMachine;
import dijon.zombiesMain.Entities.CustomEntities.PerkMachines.JugMachine;
import dijon.zombiesMain.Entities.CustomEntities.PerkMachines.MuleMachine;
import dijon.zombiesMain.Entities.CustomEntities.PerkMachines.SpeedMachine;
import dijon.zombiesMain.Entities.EntityManager;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class spawnperk implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        Player player = (Player) commandSender;

        Location location = player.getLocation();
        location.setYaw(Math.round(location.getYaw() / 90.0f) * 90);
        String string;

        if(strings.length != 1){
            string = "jug";
        }else{
            string = strings[0];
        }

        String finalString = string;
        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{
            switch (finalString){
                case "speed" -> EntityManager.summonCustomEntity(location, SpeedMachine.class);
                case "double" -> EntityManager.summonCustomEntity(location, DoubleMachine.class);
                case "mule" -> EntityManager.summonCustomEntity(location, MuleMachine.class);
                default -> EntityManager.summonCustomEntity(location, JugMachine.class);
            }
        }, 2);


        return true;

    }
}

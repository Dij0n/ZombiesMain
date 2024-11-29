package dijon.zombiesMain.Commands;

import dijon.zombiesMain.Guns.BaseGuns.BaseGuns;
import dijon.zombiesMain.Guns.Gun;
import net.kyori.adventure.text.Component;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class givegun implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        Player player = (Player) commandSender;

        if(strings.length != 1){
            player.sendMessage(Component.text("Incorrect usage! /givegun <gunID>"));
        }

        ItemStack gun = BaseGuns.getGunByID(strings[0]).getBaseGunItemStack();

        player.getInventory().addItem(gun);
        return true;
    }
}

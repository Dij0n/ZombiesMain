package dijon.zombiesMain.Commands.givegun;

import dijon.zombiesMain.Items.ItemManager;
import net.kyori.adventure.text.Component;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class givegun implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        Player player = (Player) commandSender;

        if(strings.length != 1 && strings.length != 2){
            player.sendMessage(Component.text("Incorrect usage! /givegun <gunID> <skin>"));
        }

        ItemStack gun = ItemManager.getItemStack(ItemManager.getItemByID(strings[0]));

        if(strings.length == 2){
            gun = ItemManager.getItemStack(ItemManager.getItemByID(strings[0] + "_" + strings[1]));
        }



        player.getInventory().addItem(gun);
        return true;
    }
}

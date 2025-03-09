package dijon.zombiesMain.Entities.CustomEntities.PerkMachines;

import dijon.zombiesMain.Data.Perks.Enums.Perk;
import dijon.zombiesMain.Entities.CustomEntities.PerkMachines.Templates.PerkMachine;
import dijon.zombiesMain.Items.CustomItems.Templates.CustomItem;
import dijon.zombiesMain.Items.ItemManager;
import org.bukkit.Bukkit;

public class JugMachine extends PerkMachine {

    public JugMachine() {
        super("jug_mac", Perk.JUG, 1, 3);
        localAnimationMap.put("getPerk", 2d);
    }

}

package dijon.zombiesMain.Entities.CustomEntities.PerkMachines;

import dijon.zombiesMain.Data.Perks.Enums.Perk;
import dijon.zombiesMain.Entities.CustomEntities.PerkMachines.Templates.PerkMachine;

public class SpeedMachine extends PerkMachine {

    public SpeedMachine() {
        super("speed_mac", Perk.SPEED, 1, 3);
        localAnimationMap.put("getPerk", 3.55);
    }

}

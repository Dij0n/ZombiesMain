package dijon.zombiesMain.Entities.CustomEntities.PerkMachines;

import dijon.zombiesMain.Data.Perks.Enums.Perk;
import dijon.zombiesMain.Entities.CustomEntities.PerkMachines.Templates.PerkMachine;

public class MuleMachine extends PerkMachine {

    public MuleMachine() {
        super("mule_mac", Perk.MULE, 1, 3);
        localAnimationMap.put("getPerk", 2.5);
    }

}

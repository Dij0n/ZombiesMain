package dijon.zombiesMain.Entities.CustomEntities.PerkMachines;

import dijon.zombiesMain.Data.Perks.Enums.Perk;
import dijon.zombiesMain.Entities.CustomEntities.PerkMachines.Templates.PerkMachine;
import dijon.zombiesMain.Entities.CustomEntities.PerkMachines.Templates.PerkMachineAnimator;

public class DoubleMachine extends PerkMachine {

    public DoubleMachine() {
        super("double_mac", Perk.DOUBLE, 1, 3);
        localAnimationMap.put("getPerk", 3d);
    }
}

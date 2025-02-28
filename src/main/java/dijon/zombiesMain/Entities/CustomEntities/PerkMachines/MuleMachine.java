package dijon.zombiesMain.Entities.CustomEntities.PerkMachines;

import dijon.zombiesMain.Entities.CustomEntities.PerkMachines.Templates.PerkMachine;

public class MuleMachine extends PerkMachine {

    public MuleMachine() {
        super("mule_mac");
        localAnimationMap.put("getPerk", 2.5);
        horiWidth = 1;
        vertiWidth = 3;
    }

}

package dijon.zombiesMain.Entities.CustomEntities.PerkMachines;

import dijon.zombiesMain.Entities.CustomEntities.PerkMachines.Templates.PerkMachine;

public class DoubleMachine extends PerkMachine {

    public DoubleMachine() {
        super("double_mac");
        localAnimationMap.put("getPerk", 3d);
        horiWidth = 1;
        vertiWidth = 3;
    }

}

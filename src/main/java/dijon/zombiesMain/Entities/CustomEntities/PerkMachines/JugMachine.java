package dijon.zombiesMain.Entities.CustomEntities.PerkMachines;

import dijon.zombiesMain.Entities.CustomEntities.PerkMachines.Templates.PerkMachine;

public class JugMachine extends PerkMachine {

    public JugMachine() {
        super("jug_mac");
        localAnimationMap.put("getPerk", 2d);
        horiWidth = 1;
        vertiWidth = 3;
    }

}

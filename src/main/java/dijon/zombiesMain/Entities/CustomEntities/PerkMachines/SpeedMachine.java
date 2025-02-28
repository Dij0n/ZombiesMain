package dijon.zombiesMain.Entities.CustomEntities.PerkMachines;

import dijon.zombiesMain.Entities.CustomEntities.PerkMachines.Templates.PerkMachine;

public class SpeedMachine extends PerkMachine {

    public SpeedMachine() {
        super("speed_mac");
        localAnimationMap.put("getPerk", 3.55);
        horiWidth = 1;
        vertiWidth = 3;
    }

}

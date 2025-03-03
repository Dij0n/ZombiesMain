package dijon.zombiesMain.Items.Guns.Colt;

import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;

public class PurpleColt extends Colt implements Recolor{

    public PurpleColt(){
        this.gunId = "colt_purple";
    }

    @Override
    public String getRecolorID() {
        return "colt/purple";
    }

    @Override
    public String getParentID() {
        return "colt";
    }
}

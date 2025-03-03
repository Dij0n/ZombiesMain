package dijon.zombiesMain.Items.Guns.Colt;

import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;

public class BlueColt extends Colt implements Recolor{

    public BlueColt(){
        this.gunId = "colt_blue";
    }

    @Override
    public String getRecolorID() {
        return "colt/blue";
    }

    @Override
    public String getParentID() {
        return "colt";
    }
}

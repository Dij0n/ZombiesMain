package dijon.zombiesMain.Items.Guns.Colt;

import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;

public class GoreColt extends Colt implements Recolor{

    public GoreColt(){
        this.gunId = "colt_gore";
    }

    @Override
    public String getRecolorID() {
        return "colt/gore";
    }

    @Override
    public String getParentID() {
        return "colt";
    }
}

package dijon.zombiesMain.Items.Guns.Colt;

import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;

public class OrangeColt extends Colt implements Recolor{

    public OrangeColt(){
        this.gunId = "colt_orange";
    }

    @Override
    public String getRecolorID() {
        return "colt/orange";
    }

    @Override
    public String getParentID() {
        return "colt";
    }
}

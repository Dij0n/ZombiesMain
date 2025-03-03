package dijon.zombiesMain.Items.Guns.Colt;

import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;

public class GreenColt extends Colt implements Recolor{

    public GreenColt(){
        this.gunId = "colt_green";
    }

    @Override
    public String getRecolorID() {
        return "colt/green";
    }

    @Override
    public String getParentID() {
        return "colt";
    }
}

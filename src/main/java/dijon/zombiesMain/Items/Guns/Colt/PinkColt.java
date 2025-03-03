package dijon.zombiesMain.Items.Guns.Colt;

import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;

public class PinkColt extends Colt implements Recolor{

    public PinkColt(){
        this.gunId = "colt_pink";
    }

    @Override
    public String getRecolorID() {
        return "colt/pink";
    }

    @Override
    public String getParentID() {
        return "colt";
    }
}

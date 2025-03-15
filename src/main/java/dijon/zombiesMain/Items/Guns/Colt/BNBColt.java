package dijon.zombiesMain.Items.Guns.Colt;

import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;

public class BNBColt extends Colt implements Recolor{

    public BNBColt(){
        this.gunId = "colt_bnb";
    }

    @Override
    public String getRecolorID() {
        return "colt/bnb";
    }

    @Override
    public String getParentID() {
        return "colt";
    }
}

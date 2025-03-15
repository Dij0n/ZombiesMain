package dijon.zombiesMain.Items.Guns.Colt;

import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;

public class StrongServiceColt extends Colt implements Recolor{

    public StrongServiceColt(){
        this.gunId = "colt_strongservice";
    }

    @Override
    public String getRecolorID() {
        return "colt/strongservice";
    }

    @Override
    public String getParentID() {
        return "colt";
    }
}

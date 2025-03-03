package dijon.zombiesMain.Items.Guns.Colt;

import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;

public class RedColt extends Colt implements Recolor{

    public RedColt(){
        this.gunId = "colt_red";
    }

    @Override
    public String getRecolorID() {
        return "colt/red";
    }

    @Override
    public String getParentID() {
        return "colt";
    }
}

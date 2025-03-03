package dijon.zombiesMain.Items.Guns.Colt;

import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;

public class YellowColt extends Colt implements Recolor{

    public YellowColt(){
        this.gunId = "colt_yellow";
    }

    @Override
    public String getRecolorID() {
        return "colt/yellow";
    }

    @Override
    public String getParentID() {
        return "colt";
    }
}

package dijon.zombiesMain.Items.Guns.Colt;

import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;

public class GhastColt extends Colt implements Recolor{

    public GhastColt(){
        this.gunId = "colt_ghast";
    }

    @Override
    public String getRecolorID() {
        return "colt/ghast";
    }

    @Override
    public String getParentID() {
        return "colt";
    }
}

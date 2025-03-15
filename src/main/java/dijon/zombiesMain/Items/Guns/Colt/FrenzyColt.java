package dijon.zombiesMain.Items.Guns.Colt;

import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;

public class FrenzyColt extends Colt implements Recolor{

    public FrenzyColt(){
        this.gunId = "colt_frenzy";
    }

    @Override
    public String getRecolorID() {
        return "colt/frenzy";
    }

    @Override
    public String getParentID() {
        return "colt";
    }
}

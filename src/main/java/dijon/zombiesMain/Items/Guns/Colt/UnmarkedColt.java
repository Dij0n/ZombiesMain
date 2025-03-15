package dijon.zombiesMain.Items.Guns.Colt;

import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;

public class UnmarkedColt extends Colt implements Recolor{

    public UnmarkedColt(){
        this.gunId = "colt_unmarked";
    }

    @Override
    public String getRecolorID() {
        return "colt/unmarked";
    }

    @Override
    public String getParentID() {
        return "colt";
    }
}

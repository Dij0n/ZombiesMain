package dijon.zombiesMain.Items.Guns.M14;

import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;
import dijon.zombiesMain.Items.Guns.Colt.Colt;

public class UnmarkedM14 extends M14 implements Recolor{

    public UnmarkedM14(){
        this.gunId = "m14_unmarked";
    }

    @Override
    public String getRecolorID() {
        return "m14/unmarked";
    }

    @Override
    public String getParentID() {
        return "m14";
    }
}

package dijon.zombiesMain.Items.Guns.M14;

import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;
import dijon.zombiesMain.Items.Guns.Colt.Colt;

public class MossM14 extends M14 implements Recolor{

    public MossM14(){
        this.gunId = "m14_moss";
    }

    @Override
    public String getRecolorID() {
        return "m14/moss";
    }

    @Override
    public String getParentID() {
        return "m14";
    }
}

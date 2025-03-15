package dijon.zombiesMain.Items.Guns.M14;

import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;
import dijon.zombiesMain.Items.Guns.Colt.Colt;

public class StrongServiceM14 extends M14 implements Recolor{

    public StrongServiceM14(){
        this.gunId = "m14_strongservice";
    }

    @Override
    public String getRecolorID() {
        return "m14/strongservice";
    }

    @Override
    public String getParentID() {
        return "m14";
    }
}

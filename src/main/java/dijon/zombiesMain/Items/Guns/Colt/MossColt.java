package dijon.zombiesMain.Items.Guns.Colt;

import dijon.zombiesMain.Animation.AnimatedRig;
import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;

public class MossColt extends Colt implements Recolor{

    public MossColt(){
        this.gunId = "colt_moss";
    }

    @Override
    public String getRecolorID() {
        return "colt/moss";
    }

    @Override
    public String getParentID() {
        return "colt";
    }
}

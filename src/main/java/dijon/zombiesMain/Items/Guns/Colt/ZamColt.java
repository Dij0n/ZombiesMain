package dijon.zombiesMain.Items.Guns.Colt;

import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;

public class ZamColt extends Colt implements Recolor{

    public ZamColt(){
        this.gunId = "colt_zam";
    }

    @Override
    public String getRecolorID() {
        return "colt/zam";
    }

    @Override
    public String getParentID() {
        return "colt";
    }
}

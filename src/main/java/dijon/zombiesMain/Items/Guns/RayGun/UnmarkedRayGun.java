package dijon.zombiesMain.Items.Guns.RayGun;

import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;
import dijon.zombiesMain.Items.Guns.Colt.Colt;

public class UnmarkedRayGun extends RayGun implements Recolor{

    public UnmarkedRayGun(){
        this.gunId = "raygun_unmarked";
    }

    @Override
    public String getRecolorID() {
        return "raygun/unmarked";
    }

    @Override
    public String getParentID() {
        return "raygun";
    }
}

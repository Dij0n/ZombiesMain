package dijon.zombiesMain.Items.Guns.RayGun;

import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;
import dijon.zombiesMain.Items.Guns.Colt.Colt;

public class StrongServiceRayGun extends RayGun implements Recolor{

    public StrongServiceRayGun(){
        this.gunId = "raygun_strongservice";
    }

    @Override
    public String getRecolorID() {
        return "raygun/strongservice";
    }

    @Override
    public String getParentID() {
        return "raygun";
    }
}

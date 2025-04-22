package dijon.zombiesMain.Items.Guns.M14;

import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Items.Guns.Shooting.Shooters.SpecialShooters.SemiAutoShooter;
import org.bukkit.NamespacedKey;

public class M14 extends Gun {

    public M14() {
        super("m14");
        maxReserveAmmo = 999;
        maxClipAmmo = 20;
        reserveAmmo = maxReserveAmmo;
        clipAmmo = maxClipAmmo;
        damage = 5;
        firePerSecond = 15;
        bloomAngle = Math.PI/90;
        adsBloomAngle = Math.PI/300;
        raysPerShot = 1;
        maximumRange = 60;

        runnableBehavior = SemiAutoShooter.class;

        localAnimationMap.put("reload", 2.25);
        localAnimationMap.put("inspect", 3d);
        localAnimationMap.put("unholster", 0.5);
        localAnimationMap.put("holster", 0.5);
        localAnimationMap.put("scopein", 0.25);
        localAnimationMap.put("scopeout", 0.25);
    }

    @Override
    public NamespacedKey getStaticModelPath(){
        return new NamespacedKey("minecraft", "rawguns/raw_m14");
    }

}

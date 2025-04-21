package dijon.zombiesMain.Items.Guns.Colt;

import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Items.Guns.Shooting.Shooters.SpecialShooters.SemiAutoShooter;
import org.bukkit.NamespacedKey;

public class Colt extends Gun {

    public Colt() {
        super("colt");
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

        localAnimationMap.put("reload", 2.0d);
        localAnimationMap.put("inspect", 3.3d);
        localAnimationMap.put("unholster", 0.4d);
        localAnimationMap.put("holster", 0.3d);
        localAnimationMap.put("scopein", 0.25d);
        localAnimationMap.put("scopeout", 0.25d);
    }

    @Override
    public NamespacedKey getStaticModelPath(){
        return new NamespacedKey("minecraft", "rawguns/raw_colt");
    }

}

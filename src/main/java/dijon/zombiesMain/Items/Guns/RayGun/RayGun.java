package dijon.zombiesMain.Items.Guns.RayGun;

import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Items.Guns.Shooting.Shooters.SpecialShooters.ShooterRunnable;
import org.bukkit.NamespacedKey;

public class RayGun extends Gun {

    public RayGun() {
        super("raygun");
        maxReserveAmmo = 999;
        maxClipAmmo = 20;
        reserveAmmo = maxReserveAmmo;
        clipAmmo = maxClipAmmo;
        damage = 5;
        firePerSecond = 5;
        bloomAngle = Math.PI/90;
        adsBloomAngle = Math.PI/300;
        raysPerShot = 1;
        maximumRange = 60;

        runnableBehavior = ShooterRunnable.class;

        localAnimationMap.put("reload", 4.5d);
        localAnimationMap.put("inspect", 4d);
        localAnimationMap.put("unholster", 0.5);
        localAnimationMap.put("holster", 0.5);
        localAnimationMap.put("scopein", 0.15);
        localAnimationMap.put("scopeout", 0.15);
    }

    @Override
    public NamespacedKey getStaticModelPath(){
        return new NamespacedKey("minecraft", "rawguns/raw_raygun");
    }

}

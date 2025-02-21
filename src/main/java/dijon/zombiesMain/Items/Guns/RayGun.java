package dijon.zombiesMain.Items.Guns;

import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Items.Guns.Shooting.Shooters.SpecialShooters.ShooterRunnable;
import org.bukkit.Color;
import org.bukkit.Particle;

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
        raysPerShot = 1;
        maximumRange = 60;
        particle = Particle.DUST;
        dust = new Particle.DustOptions(Color.GRAY, 1.0F);

        runnableBehavior = ShooterRunnable.class;

        overallAnimationMap.put(getGunId() + "reload", 4.5);
        overallAnimationMap.put(getGunId() + "inspect", 4d);
        overallAnimationMap.put(getGunId() + "unholster", 0.5);
        overallAnimationMap.put(getGunId() + "scopein", 0.15);
        overallAnimationMap.put(getGunId() + "scopeout", 0.15);
    }

}

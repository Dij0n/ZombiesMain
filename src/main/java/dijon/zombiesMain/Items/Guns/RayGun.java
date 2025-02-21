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

        localAnimationMap.put("reload", 4.5);
        localAnimationMap.put("inspect", 4d);
        localAnimationMap.put("unholster", 0.5);
        localAnimationMap.put("scopein", 0.15);
        localAnimationMap.put("scopeout", 0.15);
    }

}

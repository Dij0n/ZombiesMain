package dijon.zombiesMain.Items.Guns;

import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Items.Guns.Shooting.Shooters.SpecialShooters.ShooterRunnable;
import org.bukkit.Color;
import org.bukkit.Particle;

public class Ak19 extends Gun {

    public Ak19() {
        super("ak19");
        maxReserveAmmo = 999;
        maxClipAmmo = 20;
        reserveAmmo = maxReserveAmmo;
        clipAmmo = maxClipAmmo;
        damage = 5;
        firePerSecond = 10;
        bloomAngle = Math.PI/90;
        raysPerShot = 1;
        maximumRange = 60;
        particle = Particle.DUST;
        dust = new Particle.DustOptions(Color.GRAY, 1.0F);

        runnableBehavior = ShooterRunnable.class;

        overallAnimationMap.put(getGunId() + "reload", 1.65);
        overallAnimationMap.put(getGunId() + "inspect", 3.15);
        overallAnimationMap.put(getGunId() + "unholster", 1D);
        overallAnimationMap.put(getGunId() + "scopein", 0.5);
        overallAnimationMap.put(getGunId() + "scopeout", 0.5);
    }
}

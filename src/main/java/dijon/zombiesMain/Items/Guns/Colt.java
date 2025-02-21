package dijon.zombiesMain.Items.Guns;

import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Items.Guns.Shooting.Shooters.SpecialShooters.SemiAutoShooter;
import org.bukkit.Color;
import org.bukkit.Particle;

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
        raysPerShot = 1;
        maximumRange = 60;
        particle = Particle.DUST;
        dust = new Particle.DustOptions(Color.GRAY, 1.0F);

        runnableBehavior = SemiAutoShooter.class;

        overallAnimationMap.put(getGunId() + "reload", 2.7);
        overallAnimationMap.put(getGunId() + "inspect", 3.8);
        overallAnimationMap.put(getGunId() + "unholster", 0.6);
        overallAnimationMap.put(getGunId() + "scopein", 0.25);
        overallAnimationMap.put(getGunId() + "scopeout", 0.25);
    }

}

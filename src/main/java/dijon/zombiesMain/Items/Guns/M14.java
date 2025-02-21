package dijon.zombiesMain.Items.Guns;

import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Items.Guns.Shooting.Shooters.SpecialShooters.SemiAutoShooter;
import org.bukkit.Color;
import org.bukkit.Particle;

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
        raysPerShot = 1;
        maximumRange = 60;
        particle = Particle.DUST;
        dust = new Particle.DustOptions(Color.GRAY, 1.0F);

        runnableBehavior = SemiAutoShooter.class;

        overallAnimationMap.put(getGunId() + "reload", 2.15);
        overallAnimationMap.put(getGunId() + "inspect", 4.75);
        overallAnimationMap.put(getGunId() + "unholster", 1.05);
        overallAnimationMap.put(getGunId() + "scopein", 0.5);
        overallAnimationMap.put(getGunId() + "scopeout", 0.5);
    }

}

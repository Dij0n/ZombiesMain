package dijon.zombiesMain.Items.Guns;

import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Items.Guns.Shooting.Shooters.SpecialShooters.SemiAutoShooter;
import org.bukkit.Color;
import org.bukkit.Particle;

public class Olympia extends Gun {

    public Olympia() {
        super("olympia");
        maxReserveAmmo = 999;
        maxClipAmmo = 20;
        reserveAmmo = maxReserveAmmo;
        clipAmmo = maxClipAmmo;
        damage = 5;
        firePerSecond = 3;
        bloomAngle = Math.PI/90;
        raysPerShot = 5;
        maximumRange = 60;
        particle = Particle.DUST;
        dust = new Particle.DustOptions(Color.GRAY, 1.0F);

        runnableBehavior = SemiAutoShooter.class;

        overallAnimationMap.put(getGunId() + "reload", 1.95);
        overallAnimationMap.put(getGunId() + "inspect", 5d);
        overallAnimationMap.put(getGunId() + "unholster", 0.5);
        overallAnimationMap.put(getGunId() + "scopein", 0.25);
        overallAnimationMap.put(getGunId() + "scopeout", 0.25);
    }

}

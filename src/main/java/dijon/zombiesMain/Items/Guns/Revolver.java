package dijon.zombiesMain.Items.Guns;

import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Items.Guns.Shooting.Shooters.SpecialShooters.SemiAutoShooter;
import org.bukkit.Color;
import org.bukkit.Particle;

public class Revolver extends Gun {

    public Revolver() {
        super("revolver");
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

        overallAnimationMap.put(getGunId() + "reload", 3d);
        overallAnimationMap.put(getGunId() + "inspect", 3d);
        overallAnimationMap.put(getGunId() + "unholster", 1d);
        overallAnimationMap.put(getGunId() + "scopein", 0.5);
        overallAnimationMap.put(getGunId() + "scopeout", 0.5);
    }

}

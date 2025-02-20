package dijon.zombiesMain.Items.Guns;

import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Items.Guns.Shooting.Shooters.SpecialShooters.SemiAutoShooter;
import org.bukkit.Color;
import org.bukkit.Particle;

public class Olympia extends Gun {

    public Olympia() {
        gunId = "olympia";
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

        animationMap.put("reload", 1.95);
        animationMap.put("inspect", 5d);
        animationMap.put("unholster", 0.5);
        animationMap.put("scopein", 0.25);
        animationMap.put("scopeout", 0.25);
    }

}

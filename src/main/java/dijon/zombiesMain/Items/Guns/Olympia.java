package dijon.zombiesMain.Items.Guns;

import dijon.zombiesMain.Items.Guns.BaseGuns.AnimationTime;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Items.Guns.Shooting.Shooters.SpecialShooters.SemiAutoShooter;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.Sound;

public class Olympia extends Gun {

    public Olympia() {
        gunId = "olympia";
        maxReserveAmmo = 999;
        maxClipAmmo = 20;
        reserveAmmo = maxReserveAmmo;
        clipAmmo = maxClipAmmo;
        damage = 5;
        firePerSecond = 3;
        animationTime = AnimationTime.OLYMPIA;
        bloomAngle = Math.PI/90;
        raysPerShot = 5;
        maximumRange = 60;
        sound = Sound.ENTITY_FIREWORK_ROCKET_BLAST;
        particle = Particle.DUST;
        dust = new Particle.DustOptions(Color.GRAY, 1.0F);

        runnableBehavior = SemiAutoShooter.class;
    }

}

package dijon.zombiesMain.Items.Guns;

import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Items.Guns.Shooting.Shooters.SpecialShooters.ShooterRunnable;
import org.bukkit.Color;
import org.bukkit.Particle;

import java.util.HashMap;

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

        localAnimationMap.put("reload", 1.65);
        localAnimationMap.put("inspect", 3.15);
        localAnimationMap.put("unholster", 1D);
        localAnimationMap.put("scopein", 0.5);
        localAnimationMap.put("scopeout", 0.5);
    }
}

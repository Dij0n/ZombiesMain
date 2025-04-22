package dijon.zombiesMain.Items.Guns;

import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Items.Guns.Shooting.Shooters.SpecialShooters.SemiAutoShooter;
import org.bukkit.Color;
import org.bukkit.NamespacedKey;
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
        adsBloomAngle = Math.PI/300;
        raysPerShot = 1;
        maximumRange = 60;

        runnableBehavior = SemiAutoShooter.class;

        localAnimationMap.put("reload", 2.5d);
        localAnimationMap.put("inspect", 6.55d);
        localAnimationMap.put("unholster", 0.5d);
        localAnimationMap.put("holster", 0.5);
        localAnimationMap.put("scopein", 0.5);
        localAnimationMap.put("scopeout", 0.5);
    }

}

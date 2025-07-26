package dijon.zombiesMain.Items.Guns;

import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Items.Guns.Shooting.Shooters.SpecialShooters.ShooterRunnable;
import org.bukkit.Color;
import org.bukkit.NamespacedKey;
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
        adsBloomAngle = Math.PI/300;
        raysPerShot = 1;
        maximumRange = 60;

        runnableBehavior = ShooterRunnable.class;

        localAnimationMap.put("reload", 2.25d);
        localAnimationMap.put("inspect", 3.05);
        localAnimationMap.put("unholster", 0.55d);
        localAnimationMap.put("holster", 0.45d);
        localAnimationMap.put("scopein", 0.25);
        localAnimationMap.put("scopeout", 0.25);
    }

    @Override
    public NamespacedKey getStaticModelPath(){
        return new NamespacedKey("minecraft", "rawguns/raw_ak19");
    }
}

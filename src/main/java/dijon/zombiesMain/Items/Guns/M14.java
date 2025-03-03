package dijon.zombiesMain.Items.Guns;

import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Items.Guns.Shooting.Shooters.SpecialShooters.SemiAutoShooter;
import org.bukkit.Color;
import org.bukkit.NamespacedKey;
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
        adsBloomAngle = Math.PI/300;
        raysPerShot = 1;
        maximumRange = 60;

        runnableBehavior = SemiAutoShooter.class;

        localAnimationMap.put("reload", 2.15);
        localAnimationMap.put("inspect", 4.75);
        localAnimationMap.put("unholster", 1.05);
        localAnimationMap.put("holster", 0.5);
        localAnimationMap.put("scopein", 0.25);
        localAnimationMap.put("scopeout", 0.25);
    }

    @Override
    public NamespacedKey getStaticModelPath(){
        return new NamespacedKey("minecraft", "rawguns/raw_m14");
    }

}

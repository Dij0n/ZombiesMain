package dijon.zombiesMain.Items.Guns;

import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Items.Guns.Shooting.Shooters.SpecialShooters.SemiAutoShooter;
import org.bukkit.Color;
import org.bukkit.NamespacedKey;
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
        bloomAngle = Math.PI/20;
        adsBloomAngle = Math.PI/90;
        raysPerShot = 5;
        maximumRange = 60;

        runnableBehavior = SemiAutoShooter.class;

        localAnimationMap.put("reload", 3.65d);
        localAnimationMap.put("inspect", 5d);
        localAnimationMap.put("unholster", 0.5);
        localAnimationMap.put("holster", 0.5);
        localAnimationMap.put("scopein", 0.25);
        localAnimationMap.put("scopeout", 0.25);
    }

    @Override
    public NamespacedKey getStaticModelPath(){
        return new NamespacedKey("minecraft", "rawguns/raw_olympia");
    }

}

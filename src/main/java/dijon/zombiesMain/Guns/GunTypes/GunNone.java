package dijon.zombiesMain.Guns.GunTypes;

import dijon.zombiesMain.Guns.Gun;
import dijon.zombiesMain.Guns.GunID;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.Sound;

public class GunNone extends Gun {

    public GunNone() {
        id = GunID.NONE;
        maxAmmo = 0;
        maxClip = 0;
        ammo = maxAmmo;
        reserveAmmo = maxClip;
        damage = 0;
        firePerSecond = 0;
        reloadTime = 0;
        bloomAngle = 0;
        particle = Particle.DUST;
        dust = new Particle.DustOptions(Color.RED, 1.0F);

        customModelData = 0;
        sound = Sound.BLOCK_CHAIN_HIT;
    }


}

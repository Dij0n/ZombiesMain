package dijon.zombiesMain.Guns.GunTypes;

import dijon.zombiesMain.Guns.Gun;
import dijon.zombiesMain.Guns.GunID;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.Sound;

public class GunSMG extends Gun {

    public GunSMG() {
        id = GunID.SMG;
        maxAmmo = 300;
        maxClip = 30;
        ammo = maxAmmo;
        reserveAmmo = maxClip;
        damage = 3;
        firePerSecond = 15;
        reloadTime = 5;
        bloomAngle = Math.PI/30;
        particle = Particle.DUST;
        dust = new Particle.DustOptions(Color.RED, 1.0F);

        customModelData = 1;
        sound = Sound.BLOCK_CHAIN_HIT;
    }


}

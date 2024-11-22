package dijon.zombiesMain.Guns.BaseGuns;

import dijon.zombiesMain.Guns.Gun;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.Sound;

import java.util.HashMap;

public enum BaseGuns {

    SMG(new Gun(
            "smg",
            300,
            30,
            2,
            15,
            2,
            Math.PI/30,
            1,
            Sound.BLOCK_CHAIN_HIT,
            Particle.DUST,
            new Particle.DustOptions(Color.BLACK, 1.0F),
            GunItemStackBuilder.smgBuilder()));

    public static final HashMap<String, BaseGuns> gunList = new HashMap<>();

    final Gun gun;

    BaseGuns(Gun gun) {
        this.gun = gun;
        initializeGunList(this);
    }

    public Gun getGun() {
        return gun;
    }

    public static void initializeGunList(BaseGuns baseGun){
        gunList.put(baseGun.getGun().getGunId(), baseGun);
    }

    public static BaseGuns getGunByID(String id){
        return gunList.getOrDefault(id, SMG);
    }
}

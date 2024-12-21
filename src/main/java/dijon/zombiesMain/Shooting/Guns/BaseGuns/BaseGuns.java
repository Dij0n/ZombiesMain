package dijon.zombiesMain.Shooting.Guns.BaseGuns;

import dijon.zombiesMain.Shooting.Guns.Gun;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.inventory.ItemStack;

import java.awt.image.CropImageFilter;
import java.util.Collection;
import java.util.HashMap;

public enum BaseGuns {

    SMG(new Gun(
            "smg",
            300,
            30,
            2,
            15,
            1,
            Math.PI/30,
            1,
            30,
            Sound.BLOCK_CHAIN_HIT,
            Particle.DUST,
            new Particle.DustOptions(Color.RED, 1.0F),
            "ak19"
            )),
    RIFLE(new Gun(
            "rifle",
            120,
            20,
            5,
            15,
            2,
            Math.PI/90,
            1,
            60,
            Sound.ENTITY_FIREWORK_ROCKET_BLAST,
            Particle.DUST,
            new Particle.DustOptions(Color.BLUE, 1.0F),
            "colt"
    )),
    SHOTGUN(new Gun(
            "shotgun",
            70,
            6,
            10,
            2,
            2,
            Math.PI/10,
            5,
            15,
            Sound.ENTITY_GENERIC_EXPLODE,
            Particle.DUST,
            new Particle.DustOptions(Color.GREEN, 1.0F),
            "raygun"
    ));

    public static final HashMap<String, BaseGuns> gunList = new HashMap<>();

    final Gun gun;
    ItemStack itemStack;

    BaseGuns(Gun gun) {
        this.gun = gun;
    }

    public Gun getGun() {
        return gun;
    }
    public ItemStack getBaseGunItemStack(){
        return this.itemStack;
    }

    public void setBaseGunItemStack(ItemStack itemStack){
        this.itemStack = itemStack;
    }

    public static void initializeGunList(){
        gunList.put("smg", SMG);
        gunList.put("rifle", RIFLE);
        gunList.put("shotgun", SHOTGUN);

    }

    public static void initializeItemStacks(){
        SMG.setBaseGunItemStack(GunItemStackBuilder.smgBuilder());
        RIFLE.setBaseGunItemStack(GunItemStackBuilder.rifleBuilder());
        SHOTGUN.setBaseGunItemStack(GunItemStackBuilder.shotgunBuilder());
    }

    public static BaseGuns getGunByID(String id){
        return gunList.getOrDefault(id, SMG);
    }
    public static Collection<BaseGuns> getGunList(){
        return gunList.values();
    }
}

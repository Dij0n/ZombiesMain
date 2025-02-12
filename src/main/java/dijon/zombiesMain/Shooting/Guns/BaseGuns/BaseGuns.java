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

    COLT(new Gun(
            "colt",
            999,
            20,
            5,
            15,
            AnimationTime.COLT,
            Math.PI/90,
            1,
            60,
            true,
            Sound.ENTITY_FIREWORK_ROCKET_BLAST,
            Particle.DUST,
            new Particle.DustOptions(Color.GRAY, 1.0F),
            "colt"
    )),
    AK19(new Gun(
            "ak19",
            999,
            20,
            5,
            15,
            AnimationTime.AK19,
            Math.PI/90,
            1,
            60,
            false,
            Sound.ENTITY_FIREWORK_ROCKET_BLAST,
            Particle.DUST,
            new Particle.DustOptions(Color.GRAY, 1.0F),
            "ak19"
            )),
    OLYMPIA(new Gun(
            "olympia",
            999,
            20,
            5,
            3,
            AnimationTime.OLYMPIA,
            Math.PI/90,
            5,
            60,
            true,
            Sound.ENTITY_FIREWORK_ROCKET_BLAST,
            Particle.DUST,
            new Particle.DustOptions(Color.GRAY, 1.0F),
            "olympia"
    )),
    REVOLVER(new Gun(
            "revolver",
            999,
            20,
            5,
            15,
            AnimationTime.REVOLVER,
            Math.PI/90,
            1,
            60,
            true,
            Sound.ENTITY_FIREWORK_ROCKET_BLAST,
            Particle.DUST,
            new Particle.DustOptions(Color.GRAY, 1.0F),
            "revolver"
    )),
    RAYGUN(new Gun(
            "raygun",
            999,
            20,
            5,
            5,
            AnimationTime.RAYGUN,
            Math.PI/90,
            1,
            60,
            false,
            Sound.ENTITY_FIREWORK_ROCKET_BLAST,
            Particle.DUST,
            new Particle.DustOptions(Color.GRAY, 1.0F),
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
        gunList.put("ak19", AK19);
        gunList.put("colt", COLT);
        gunList.put("olympia", OLYMPIA);
        gunList.put("revolver", REVOLVER);
        gunList.put("raygun", RAYGUN);
    }

    public static void initializeItemStacks(){
        AK19.setBaseGunItemStack(GunItemStackBuilder.ak19Builder());
        COLT.setBaseGunItemStack(GunItemStackBuilder.coltBuilder());
        OLYMPIA.setBaseGunItemStack(GunItemStackBuilder.olympiaBuilder());
        REVOLVER.setBaseGunItemStack(GunItemStackBuilder.revolverBuilder());
        RAYGUN.setBaseGunItemStack(GunItemStackBuilder.raygunBuilder());

    }

    public static BaseGuns getGunByID(String id){
        return gunList.getOrDefault(id, COLT);
    }
    public static Collection<BaseGuns> getGunList(){
        return gunList.values();
    }
}

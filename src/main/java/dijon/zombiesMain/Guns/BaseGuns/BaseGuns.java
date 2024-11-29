package dijon.zombiesMain.Guns.BaseGuns;

import dijon.zombiesMain.Guns.Gun;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.Collection;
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
            new Particle.DustOptions(Color.RED, 1.0F)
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
    }

    public static void initializeItemStacks(){
        SMG.setBaseGunItemStack(GunItemStackBuilder.smgBuilder());
    }

    public static BaseGuns getGunByID(String id){
        return gunList.getOrDefault(id, SMG);
    }
    public static Collection<BaseGuns> getGunList(){
        return gunList.values();
    }
}

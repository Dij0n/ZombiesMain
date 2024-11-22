package dijon.zombiesMain.Guns;

import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public abstract class Gun {

    public GunID id;
    public int maxAmmo;
    public int maxClip;
    public int ammo;
    public int reserveAmmo;
    public double damage;
    public double firePerSecond;
    public double reloadTime;
    public int customModelData;
    public double bloomAngle;
    public Sound sound;
    public Particle particle;
    public Particle.DustOptions dust;

    public ItemStack getItemStack(){
        ItemStack item = new ItemStack(Material.PRISMARINE_SHARD);
        ItemMeta meta = item.getItemMeta();
        meta.setCustomModelData(customModelData);
        item.setItemMeta(meta);
        return item;
    }

    public void reduceAmmo(){
        this.ammo--;
    }

    public void reload(){

        if(ammo == maxClip) return; //Don't reload on a full clip
        if(reserveAmmo == 0) return; //Don't reload if reserve is empty

        int ammoToReload = maxClip - ammo;

        if(reserveAmmo < ammoToReload){ //If reserve is not full enough to fully reload, do a partial reload
            ammo += reserveAmmo;
            reserveAmmo = 0;
        }else{
            reserveAmmo -= ammoToReload; //If all's good all's good
            ammo = maxClip;
        }



    }


    //----------------------------
    //---GETTER AND SETTERS-------
    //----------------------------

    //"This is where we send the evil ones"


    public int getMaxAmmo() {
        return maxAmmo;
    }
    public int getMaxClip() {
        return maxClip;
    }
    public int getAmmo() {
        return ammo;
    }
    public int getReserveAmmo() {
        return reserveAmmo;
    }
    public double getDamage() {
        return damage;
    }
    public double getFirePerSecond() {
        return firePerSecond;
    }
    public double getReloadTime() {
        return reloadTime;
    }
    public int getCustomModelData() {
        return customModelData;
    }
    public double getBloomAngle() {
        return bloomAngle;
    }
    public Sound getSound() {
        return sound;
    }
    public Particle getParticle() {
        return particle;
    }
    public Particle.DustOptions getDust() {
        return dust;
    }
}

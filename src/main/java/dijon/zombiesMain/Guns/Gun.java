package dijon.zombiesMain.Guns;

import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.inventory.ItemStack;

public class Gun {

    String gunId;
    public int maxReserveAmmo;
    public int maxClipAmmo;
    public int reserveAmmo;
    public int clipAmmo;
    public double damage;
    public double firePerSecond;
    public double reloadTime;
    public double bloomAngle;
    public int raysPerShot;
    public Sound sound;
    public Particle particle;
    public Particle.DustOptions dust;

    public ItemStack itemStack;

    public Gun(String gunId, int maxReserveAmmo, int maxClipAmmo, double damage, double firePerSecond, double reloadTime, double bloomAngle, int raysPerShot, Sound sound, Particle particle, Particle.DustOptions dust, ItemStack itemStack) {
        this.gunId = gunId;
        this.maxReserveAmmo = maxReserveAmmo;
        this.maxClipAmmo = maxClipAmmo;
        this.reserveAmmo = maxReserveAmmo;
        this.clipAmmo = maxClipAmmo;
        this.damage = damage;
        this.firePerSecond = firePerSecond;
        this.reloadTime = reloadTime;
        this.bloomAngle = bloomAngle;
        this.raysPerShot = raysPerShot;
        this.sound = sound;
        this.particle = particle;
        this.dust = dust;
        this.itemStack = itemStack;
    }

    public Gun(Gun gun){
        this.maxReserveAmmo = gun.maxReserveAmmo;
        this.maxClipAmmo = gun.maxClipAmmo;
        this.reserveAmmo = gun.maxReserveAmmo;
        this.clipAmmo = gun.maxClipAmmo;
        this.damage = gun.damage;
        this.firePerSecond = gun.firePerSecond;
        this.reloadTime = gun.reloadTime;
        this.bloomAngle = gun.bloomAngle;
        this.raysPerShot = gun.raysPerShot;
        this.sound = gun.sound;
        this.particle = gun.particle;
        this.dust = gun.dust;
        this.itemStack = gun.itemStack;
    } //Cloning

    //----------------------------
    //-------FUNCTIONALITY--------
    //----------------------------

    public void reduceAmmo(){
        this.clipAmmo--;
    }

    public void reload(){

        if(clipAmmo == maxClipAmmo) return; //Don't reload on a full clip
        if(reserveAmmo == 0) return; //Don't reload if reserve is empty

        int ammoToReload = maxClipAmmo - clipAmmo;

        if(reserveAmmo < ammoToReload){ //If reserve is not full enough to fully reload, do a partial reload
            clipAmmo += reserveAmmo;
            reserveAmmo = 0;
        }else{
            reserveAmmo -= ammoToReload; //If all's good all's good
            clipAmmo = maxClipAmmo;
        }



    }

    //----------------------------
    //---GETTER AND SETTERS-------
    //----------------------------

    //"Fuck lombok im awesome" - an insane man

    public String getGunId() {
        return gunId;
    }
    public ItemStack getItemStack() {
        return itemStack;
    }
    public int getRaysPerShot() {
        return raysPerShot;
    }
    public int getMaxReserveAmmo() {
        return maxReserveAmmo;
    }
    public int getMaxClipAmmo() {
        return maxClipAmmo;
    }
    public int getClipAmmo() {
        return clipAmmo;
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

    public void setClipAmmo(int clipAmmo) {
        this.clipAmmo = clipAmmo;
    }
    public void setReserveAmmo(int reserveAmmo) {
        this.reserveAmmo = reserveAmmo;
    }

}

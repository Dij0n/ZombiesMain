package dijon.zombiesMain.Shooting.Guns;

import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Shooting.Guns.BaseGuns.AnimationTime;
import dijon.zombiesMain.Shooting.Guns.BaseGuns.BaseGuns;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.util.Vector;

import java.util.Random;

public class Gun {

    String gunId;
    public int maxReserveAmmo;
    public int maxClipAmmo;
    public int reserveAmmo;
    public int clipAmmo;
    public double damage;
    public double firePerSecond;
    public AnimationTime animationTime;
    public double bloomAngle;
    public int raysPerShot;
    public int maximumRange;
    public boolean semiAuto;
    public Sound sound;
    public Particle particle;
    public Particle.DustOptions dust;
    public String animationID;

    public Gun(String gunId, int maxReserveAmmo, int maxClipAmmo, double damage, double firePerSecond, AnimationTime animationTime, double bloomAngle, int raysPerShot, int maximumRange, boolean semiAuto, Sound sound, Particle particle, Particle.DustOptions dust, String animationID) {
        this.gunId = gunId;
        this.maxReserveAmmo = maxReserveAmmo;
        this.maxClipAmmo = maxClipAmmo;
        this.reserveAmmo = maxReserveAmmo;
        this.clipAmmo = maxClipAmmo;
        this.damage = damage;
        this.firePerSecond = firePerSecond;
        this.animationTime = animationTime;
        this.bloomAngle = bloomAngle;
        this.raysPerShot = raysPerShot;
        this.maximumRange = maximumRange;
        this.semiAuto = semiAuto;
        this.sound = sound;
        this.particle = particle;
        this.dust = dust;
        this.animationID = animationID;
    }

    public Gun(Gun gun){ //Cloning
        this.gunId = gun.gunId;
        this.maxReserveAmmo = gun.maxReserveAmmo;
        this.maxClipAmmo = gun.maxClipAmmo;
        this.reserveAmmo = gun.maxReserveAmmo;
        this.clipAmmo = gun.maxClipAmmo;
        this.damage = gun.damage;
        this.firePerSecond = gun.firePerSecond;
        this.animationTime = gun.animationTime;
        this.bloomAngle = gun.bloomAngle;
        this.raysPerShot = gun.raysPerShot;
        this.maximumRange = gun.maximumRange;
        this.semiAuto = gun.semiAuto;
        this.sound = gun.sound;
        this.particle = gun.particle;
        this.dust = gun.dust;
        this.animationID = gun.animationID;
    }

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
    public AnimationTime getAnimationTimes(){
        return animationTime;
    }
    public int getMaximumRange(){
        return maximumRange;
    }
    public double getBloomAngle() {
        return bloomAngle;
    }
    public boolean isSemiAuto(){
        return semiAuto;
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
    public String getAnimationID(){
        return animationID;
    }

    public void setClipAmmo(int clipAmmo) {
        this.clipAmmo = clipAmmo;
    }
    public void setReserveAmmo(int reserveAmmo) {
        this.reserveAmmo = reserveAmmo;
    }

    //----------------------------
    //----------HELPERS-----------
    //----------------------------

    public Particle.DustOptions getRandomizedDust(int variation){

        Color color = this.getDust().getColor();

        int red = color.getRed();
        int green = color.getGreen();
        int blue = color.getBlue();

        int brightnessMod = randomVariation(variation);

        red = clamp(red + brightnessMod, 0, 255);
        green = clamp(green + brightnessMod, 0, 255);
        blue = clamp(blue + brightnessMod, 0, 255);

        return new Particle.DustOptions(Color.fromRGB(red, green, blue), 0.5f);
    }

    private int randomVariation(int variation) {
        Random random = new Random();
        return random.nextInt(variation * 2 + 1) - variation;
    }

    private int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    public Location getGunSmokeLocation(Player p){
        //---Vector magic to place the muzzle smoke---
        Vector playerDirectionYZeroed = p.getEyeLocation().getDirection().setY(0);
        playerDirectionYZeroed.rotateAroundY(Math.PI/2);
        Vector playerLookPerpAxis = p.getEyeLocation().getDirection().crossProduct(playerDirectionYZeroed);
        Vector rotatedAroundPep = p.getEyeLocation().getDirection().rotateAroundAxis(playerLookPerpAxis, -Math.PI/4.5);
        rotatedAroundPep.rotateAroundAxis(p.getEyeLocation().getDirection(), Math.PI/4);
        return p.getEyeLocation().add(rotatedAroundPep.multiply(0.7));
        //---Vector magic to place the muzzle smoke---
    }

    //----------------------------
    //-------STATIC HELPERS-------
    //----------------------------

    public static boolean isGun(ItemStack itemStack) {
        if(itemStack == null) return false;
        if (!itemStack.hasItemMeta()) return false;
        return itemStack.getPersistentDataContainer().has(Keys.GUN.key());
    }

    public static Gun getGunOffItemStack(ItemStack itemStack) {
        if (!Gun.isGun(itemStack)) return null;

        String gunID = itemStack.getPersistentDataContainer().get(Keys.GUN.key(), PersistentDataType.STRING);

        Gun gun = new Gun(BaseGuns.getGunByID(gunID).getGun());

        gun.setClipAmmo(itemStack.getPersistentDataContainer().get(Keys.CLIP.key(), PersistentDataType.INTEGER).intValue());
        gun.setReserveAmmo(itemStack.getPersistentDataContainer().get(Keys.RESERVE.key(), PersistentDataType.INTEGER).intValue());

//        Bukkit.getLogger().info("Grabbing Clip: " + itemStack.getPersistentDataContainer().get(Keys.CLIP.key(), PersistentDataType.INTEGER).intValue());
//        Bukkit.getLogger().info("Grabbing Resv: " + itemStack.getPersistentDataContainer().get(Keys.RESERVE.key(), PersistentDataType.INTEGER).intValue());

        return gun;
    }

}

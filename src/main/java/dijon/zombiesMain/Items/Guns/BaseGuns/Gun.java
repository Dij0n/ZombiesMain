package dijon.zombiesMain.Items.Guns.BaseGuns;

import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Data.Players.PlayerData;
import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Data.Status;
import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;
import dijon.zombiesMain.Items.CustomItems.Templates.CustomAnimatedItem;
import dijon.zombiesMain.Items.CustomItems.Interfaces.Clickable;
import dijon.zombiesMain.Items.CustomItems.Interfaces.Crouchable;
import dijon.zombiesMain.Items.ItemManager;
import dijon.zombiesMain.Items.Guns.Shooting.Shooters.SpecialShooters.ShooterRunnable;
import dijon.zombiesMain.Other.ScheduleHelper;
import dijon.zombiesMain.ZombiesMain;
import net.kyori.adventure.text.Component;
import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.util.Vector;

import java.util.HashMap;
import java.util.UUID;

public abstract class Gun extends CustomAnimatedItem implements Clickable, Crouchable {

    public static final HashMap<UUID, Gun> playerHeldGuns = new HashMap<>();

    Player p = null;

    public String gunId;
    public int maxReserveAmmo;
    public int maxClipAmmo;
    public int reserveAmmo;
    public int clipAmmo;
    public double damage;
    public double firePerSecond;
    public double bloomAngle;
    public double adsBloomAngle;
    public int raysPerShot;
    public int maximumRange;

    public Class<? extends ShooterRunnable> runnableBehavior;
    public ShooterRunnable currentRunnable = null;

    public Gun(String gunId){
        super(gunId);
        this.gunId = gunId;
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
    //-------SHOOTING------------
    //----------------------------


    public void startOrContinueShooting(){
        if(currentRunnable == null){
            try{
                currentRunnable = runnableBehavior.getDeclaredConstructor(ZombiesMain.class, Player.class, Gun.class).newInstance(ZombiesMain.instance, p, this);
            }catch (Exception ignored){}
        }else{
            currentRunnable.refresh();
        }
    }

    public void cancelShooting(){
        if(currentRunnable != null){
            currentRunnable.fullCancel();
        }
        currentRunnable = null;
    }

    public void makeRunnableNull(){
        currentRunnable = null;
    }

    public void reloadAttempt(){

        if(clipAmmo >= maxClipAmmo) return;
        if(PlayerDataManager.getStatus(p).equals(Status.RELOADING)) return;

        getAnimator(p).startReloadAnimation();
        PlayerDataManager.setStatus(p, Status.RELOADING);

        long reloadTicks = (long) (getAnimationTimes().get("reload") * 20);

        ScheduleHelper.runLater(()->{
            if(getCurrentlyEquippedGun(p) == null) return;
            if(!getCurrentlyEquippedGun(p).getGunId().equals(gunId)) return;

            PlayerDataManager.setStatus(p, Status.IDLE);
            reload();
        }, reloadTicks);
    }

    //----------------------------
    //-------ANIMATION---------------
    //----------------------------

    @Override
    public GunHeldItemAnimator getAnimator(Player player){
        return new GunHeldItemAnimator(getCurrentlyEquippedGun(player));
    }

    //----------------------------
    //-------INPUTS---------------
    //----------------------------

    @Override
    public void onLeftClick(PlayerInteractEvent e){

    }

    @Override
    public void onRightClick(PlayerInteractEvent e){
        Player localPlayer = e.getPlayer();
        if(getCurrentlyEquippedGun(localPlayer) == null) return;
        getCurrentlyEquippedGun(localPlayer).startOrContinueShooting();
    }

    @Override
    public void onCrouch(PlayerToggleSneakEvent e){
        Player localPlayer = e.getPlayer();
        if(getCurrentlyEquippedGun(localPlayer) == null) return;
        getAnimator(localPlayer).startScoping();
    }

    @Override
    public void onUncrouch(PlayerToggleSneakEvent e){
        Player localPlayer = e.getPlayer();
        if(getCurrentlyEquippedGun(localPlayer) == null) return;
        getAnimator(localPlayer).stopScoping();
    }

    //----------------------------
    //----------DATA--------------
    //----------------------------

    public static Gun getCurrentlyEquippedGun(Player p) {
        return playerHeldGuns.get(p.getUniqueId());
    }

    public static void setCurrentlyEquippedGun(Player p, Gun currentlyEquipped) {
        Gun previousGun = playerHeldGuns.get(p.getUniqueId());
        if (previousGun != null) {
            previousGun.cancelShooting();
        }

        playerHeldGuns.put(p.getUniqueId(), currentlyEquipped);
        if(currentlyEquipped != null){
            currentlyEquipped.setPlayer(p);
        }
    }

    //----------------------------
    //---GETTER AND SETTERS-------
    //----------------------------

    //"Fuck lombok im awesome"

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
    public int getMaximumRange(){
        return maximumRange;
    }
    public double getBloomAngle() {
        return bloomAngle;
    }
    public double getADSBloomAngle() {
        return adsBloomAngle;
    }
    public Player getPlayer(){
        return p;
    }

    public void setClipAmmo(int clipAmmo) {
        this.clipAmmo = clipAmmo;
    }
    public void setReserveAmmo(int reserveAmmo) {
        this.reserveAmmo = reserveAmmo;
    }
    public void setPlayer(Player player){
        p = player;
    }

    //----------------------------
    //----------HELPERS-----------
    //----------------------------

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
        return itemStack.getPersistentDataContainer().has(Keys.GUN);
    }

    public static Gun getGunOffItemStack(ItemStack itemStack) {
        if (!Gun.isGun(itemStack)) return null;

        String gunID = itemStack.getPersistentDataContainer().get(Keys.GUN, PersistentDataType.STRING);

        Gun gun = ItemManager.getNewItemInstanceByID(gunID);

        gun.setClipAmmo(itemStack.getPersistentDataContainer().get(Keys.CLIP, PersistentDataType.INTEGER).intValue());
        gun.setReserveAmmo(itemStack.getPersistentDataContainer().get(Keys.RESERVE, PersistentDataType.INTEGER).intValue());

        return gun;
    }

    @Override
    public ItemStack buildItemStack(){
        ItemStack itemStack = new ItemStack(Material.BLAZE_ROD);
        ItemMeta meta = itemStack.getItemMeta();
        meta.getPersistentDataContainer().set(Keys.GUN, PersistentDataType.STRING, this.getGunId());
        meta.getPersistentDataContainer().set(Keys.CLIP, PersistentDataType.INTEGER, this.getClipAmmo());
        meta.getPersistentDataContainer().set(Keys.RESERVE, PersistentDataType.INTEGER, this.getReserveAmmo());
        meta.displayName(Component.text(this.getGunId().toUpperCase()));
        itemStack.setItemMeta(meta);
        return itemStack;
    }

    @Override
    public String getItemID(){
        return this.gunId;
    }

    public NamespacedKey getMuzzleBarrelModel(){
        return new NamespacedKey("animated_java", "blueprint/" + getItemID() + "/flash");
    }


}

package dijon.zombiesMain.Items.Guns.BaseGuns;

import dijon.zombiesMain.Animation.SoundManager;
import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Data.Status;
import dijon.zombiesMain.Items.CustomItems.Templates.CustomItem;
import dijon.zombiesMain.Items.CustomItems.Interfaces.Animated;
import dijon.zombiesMain.Items.CustomItems.Interfaces.Clickable;
import dijon.zombiesMain.Items.CustomItems.Interfaces.Crouchable;
import dijon.zombiesMain.Items.ItemManager;
import dijon.zombiesMain.Items.Guns.Shooting.Shooters.SpecialShooters.ShooterRunnable;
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
import java.util.Random;

public abstract class Gun extends CustomItem implements Clickable, Crouchable, Animated {

    Player p = null;
    public HashMap<String, Double> localAnimationMap = new HashMap<>();

    public String gunId;
    public int maxReserveAmmo;
    public int maxClipAmmo;
    public int reserveAmmo;
    public int clipAmmo;
    public double damage;
    public double firePerSecond;
    public double bloomAngle;
    public int raysPerShot;
    public int maximumRange;
    public Particle particle;
    public Particle.DustOptions dust;

    public Class<? extends ShooterRunnable> runnableBehavior;
    public ShooterRunnable currentRunnable = null;
    public GunHeldItemAnimator gunHeldItemAnimator;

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
        refreshHolder();
        addHolder(p);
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

    public void refreshHolder(){
        if(currentRunnable == null) return;
        currentRunnable.refresh();
    }

    public void addHolder(Player p){
        if(currentRunnable != null) return;
        try{
            currentRunnable = runnableBehavior.getDeclaredConstructor(ZombiesMain.class, Player.class, Gun.class).newInstance(ZombiesMain.instance, p, this);
        }catch (Exception ignored){}
    }

    public void reloadAttempt(){

        if(clipAmmo >= maxClipAmmo) return;
        if(PlayerDataManager.getStatus(p).equals(Status.RELOADING)) return;

        playReloadSound(p);
        getAnimator(p).startReloadAnimation();
        PlayerDataManager.setStatus(p, Status.RELOADING);

        long reloadTicks = (long) (getAnimationTimes().get("reload") * 20);

        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, () -> {

            if(PlayerDataManager.getCurrentlyEquipped(p) == null) return;
            if(!PlayerDataManager.getCurrentlyEquipped(p).getGunId().equals(gunId)) return;

            PlayerDataManager.setStatus(p, Status.IDLE);
            reload();
        }, reloadTicks);
    }

    //----------------------------
    //-------ANIMATION---------------
    //----------------------------

    @Override
    public GunHeldItemAnimator getAnimator(Player player){
        return new GunHeldItemAnimator(PlayerDataManager.getCurrentlyEquipped(player));
    }

    @Override
    public HashMap<String, Double> getAnimationTimes() {
        return localAnimationMap;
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
        if(PlayerDataManager.getCurrentlyEquipped(localPlayer) == null) return;
        PlayerDataManager.getCurrentlyEquipped(localPlayer).startOrContinueShooting();
    }

    @Override
    public void onCrouch(PlayerToggleSneakEvent e){
        Player localPlayer = e.getPlayer();
        if(PlayerDataManager.getCurrentlyEquipped(localPlayer) == null) return;
        getAnimator(localPlayer).startScoping();
    }

    @Override
    public void onUncrouch(PlayerToggleSneakEvent e){
        Player localPlayer = e.getPlayer();
        if(PlayerDataManager.getCurrentlyEquipped(localPlayer) == null) return;
        getAnimator(localPlayer).stopScoping();
    }

    //----------------------------
    //---------SOUNDS-------------
    //----------------------------

    public void playShotSound(Player p){
        SoundManager.playSoundLocally(p, getGunId() + ".shot", 0.3f);
    }

    public void playReloadSound(Player p){
        SoundManager.playSoundLocally(p, getGunId() + ".reload", 0.3f);
    }

    public void playInspectSound(Player p){
        SoundManager.playSoundLocally(p, getGunId() + ".inspect", 0.3f);
    }

    public void playHolsterSound(Player p){
        SoundManager.playSoundLocally(p, getGunId() + ".holster", 0.3f);
    }

    public void playUnholsterSound(Player p){
        SoundManager.playSoundLocally(p, getGunId() + ".unholster", 0.3f);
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
    public Particle getParticle() {
        return particle;
    }
    public Particle.DustOptions getDust() {
        return dust;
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

        Gun gun = (Gun) ItemManager.getNewItemInstanceByID(gunID);

        gun.setClipAmmo(itemStack.getPersistentDataContainer().get(Keys.CLIP.key(), PersistentDataType.INTEGER).intValue());
        gun.setReserveAmmo(itemStack.getPersistentDataContainer().get(Keys.RESERVE.key(), PersistentDataType.INTEGER).intValue());

        return gun;
    }

    @Override
    public ItemStack buildItemStack(){
        ItemStack itemStack = new ItemStack(Material.BLAZE_ROD);
        ItemMeta meta = itemStack.getItemMeta();
        meta.getPersistentDataContainer().set(Keys.GUN.key(), PersistentDataType.STRING, this.getGunId());
        meta.getPersistentDataContainer().set(Keys.CLIP.key(), PersistentDataType.INTEGER, this.getClipAmmo());
        meta.getPersistentDataContainer().set(Keys.RESERVE.key(), PersistentDataType.INTEGER, this.getReserveAmmo());
        meta.displayName(Component.text(this.getGunId().toUpperCase()));
        itemStack.setItemMeta(meta);
        return itemStack;
    }

    @Override
    public String getItemID(){
        return this.gunId;
    }

}

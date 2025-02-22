package dijon.zombiesMain.Data.Players;

import dijon.zombiesMain.Animation.AnimatedHeldRig;
import dijon.zombiesMain.Data.Status;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Items.ItemManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.UUID;

public class PlayerDataManager {

    private static final HashMap<UUID, PlayerData> playerList = new HashMap<>();

    public static void registerPlayer(UUID uuid) {
        if (playerList.containsKey(uuid)) return;
        playerList.put(uuid, new PlayerData(uuid));
    }

    //------POINTS------
    public static void increasePoints(Player p, int points){
        if(playerList.containsKey(p.getUniqueId())){
            playerList.get(p.getUniqueId()).incPoints(points);
        }else{
            PlayerData pd = new PlayerData(p.getUniqueId());
            playerList.put(p.getUniqueId(), pd);
        }
    }
    public static void decreasePoints(Player p, int points){
        if(playerList.containsKey(p.getUniqueId())){
            playerList.get(p.getUniqueId()).decPoints(points);
        }else{
            PlayerData pd = new PlayerData(p.getUniqueId());
            playerList.put(p.getUniqueId(), pd);
        }
    }
    public static int getPoints(Player p){
        if(playerList.containsKey(p.getUniqueId())){
            return playerList.get(p.getUniqueId()).getPoints();
        }else{
            PlayerData pd = new PlayerData(p.getUniqueId());
            playerList.put(p.getUniqueId(), pd);
            return 0;
        }
    }


    //------GUN------
    public static Gun getCurrentlyEquipped(Player p) {
        return playerList.getOrDefault(p.getUniqueId(), new PlayerData(p.getUniqueId())).getCurrentlyEquipped();
    }

    public static void setCurrentlyEquipped(Player p, Gun currentlyEquipped) {
        playerList.putIfAbsent(p.getUniqueId(), new PlayerData(p.getUniqueId()));
        playerList.get(p.getUniqueId()).setCurrentlyEquipped(currentlyEquipped);
        if(currentlyEquipped != null){
            playerList.get(p.getUniqueId()).getCurrentlyEquipped().setPlayer(p);
        }
    }

    //------ANIMATED------

    public static AnimatedHeldRig getAnimatedRig(Player p) {
        return playerList.getOrDefault(p.getUniqueId(), new PlayerData(p.getUniqueId())).getHeldAnimatedRig();
    }

    public static void setAnimatedRig(Player p, AnimatedHeldRig animatedHeldRig) {
        playerList.putIfAbsent(p.getUniqueId(), new PlayerData(p.getUniqueId()));
        playerList.get(p.getUniqueId()).setHeldAnimatedRig(animatedHeldRig);
    }

    public static void removeAnimatedRig(Player p) {
        playerList.putIfAbsent(p.getUniqueId(), new PlayerData(p.getUniqueId()));
        playerList.get(p.getUniqueId()).setHeldAnimatedRig(null);
    }

    //------STATUS------
    public static Status getStatus(Player p) {
        return playerList.getOrDefault(p.getUniqueId(), new PlayerData(p.getUniqueId())).getStatus();
    }
    public static void setStatus(Player p, Status status) {
        playerList.putIfAbsent(p.getUniqueId(), new PlayerData(p.getUniqueId()));
        playerList.get(p.getUniqueId()).setStatus(status);
    }


    //------SUPER-AWESOME-GUN-METHODS!!-------

    public static void applyGunToPlayer(Player p, String gunID){

        //Remove old gun
        if(getCurrentlyEquipped(p) != null){
            getCurrentlyEquipped(p).getAnimator(p).removeRig();
            PlayerDataManager.getCurrentlyEquipped(p).cancelShooting();
            PlayerDataManager.setCurrentlyEquipped(p, null);
        }

        //Set new gun
        ItemStack item = ItemManager.getItemStack(ItemManager.getItemByID(gunID));
        p.getInventory().setItem(p.getInventory().getHeldItemSlot(), item);
        Gun newGun = Gun.getGunOffItemStack(item);
        PlayerDataManager.setCurrentlyEquipped(p, newGun);
        newGun.getAnimator(p).summonRig();
    }





}

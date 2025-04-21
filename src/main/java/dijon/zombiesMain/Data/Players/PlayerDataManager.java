package dijon.zombiesMain.Data.Players;

import dijon.zombiesMain.Animation.AnimatedRigExtensions.AnimatedHeldRig;
import dijon.zombiesMain.Data.Perks.Enums.Perk;
import dijon.zombiesMain.Data.Perks.Templates.OnEquip;
import dijon.zombiesMain.Data.Status;
import dijon.zombiesMain.Items.CustomItems.Templates.CustomAnimatedItem;
import dijon.zombiesMain.Items.CustomItems.Templates.CustomItem;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Items.ItemManager;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.*;

public class PlayerDataManager {

    private static final HashMap<UUID, PlayerData> playerList = new HashMap<>();

    public static void registerPlayer(UUID uuid) {
        if (playerList.containsKey(uuid)) return;
        playerList.put(uuid, new PlayerData(uuid));
    }

    //------------------
    //------POINTS------
    //------------------

    public static void increasePoints(Player p, int points){
        if(playerList.containsKey(p.getUniqueId())){
            playerList.get(p.getUniqueId()).incPoints(points);
        }else{
            PlayerData pd = new PlayerData(p.getUniqueId());
            playerList.put(p.getUniqueId(), pd);
        }
    }
    public static void decreasePoints(Player p, int points){
        playerList.putIfAbsent(p.getUniqueId(), new PlayerData(p.getUniqueId()));
        playerList.get(p.getUniqueId()).decPoints(points);
    }
    public static int getPoints(Player p){
        playerList.putIfAbsent(p.getUniqueId(), new PlayerData(p.getUniqueId()));
        return playerList.get(p.getUniqueId()).getPoints();
    }

    //---------------
    //------GUN------
    //---------------

    public static Gun getCurrentlyEquippedGun(Player p) {
        return playerList.getOrDefault(p.getUniqueId(), new PlayerData(p.getUniqueId())).getCurrentlyEquippedGun();
    }

    public static void setCurrentlyEquippedGun(Player p, Gun currentlyEquipped) {
        playerList.putIfAbsent(p.getUniqueId(), new PlayerData(p.getUniqueId()));
        playerList.get(p.getUniqueId()).setCurrentlyEquippedGun(currentlyEquipped);
        if(currentlyEquipped != null){
            playerList.get(p.getUniqueId()).getCurrentlyEquippedGun().setPlayer(p);
        }
    }

    //-----------------
    //------PERKS------
    //-----------------

    public static List<Perk> getPerks(Player p){
        playerList.putIfAbsent(p.getUniqueId(), new PlayerData(p.getUniqueId()));
        return playerList.get(p.getUniqueId()).getPerks();
    }

    public static boolean hasPerk(Player p, Perk perk){
        return getPerks(p).contains(perk);
    }

    public static void addPerk(Player p, Perk perk){
        playerList.putIfAbsent(p.getUniqueId(), new PlayerData(p.getUniqueId()));
        playerList.get(p.getUniqueId()).addPerk(perk);
        if(perk.getPerk() instanceof OnEquip onEquip){
            onEquip.onEquip(p);
        }
    }

    public static void removePerk(Player p, Perk perk){
        playerList.putIfAbsent(p.getUniqueId(), new PlayerData(p.getUniqueId()));
        playerList.get(p.getUniqueId()).removePerk(perk);
        if(perk.getPerk() instanceof OnEquip onEquip){
            onEquip.onDequip(p);
        }
    }

    public static void clearPerks(Player p){
        playerList.putIfAbsent(p.getUniqueId(), new PlayerData(p.getUniqueId()));

        Set<OnEquip> deEquipList = new HashSet<>();
        for(Perk perk : playerList.get(p.getUniqueId()).getPerks()){
            if(perk.getPerk() instanceof OnEquip onEquip){
                deEquipList.add(onEquip);
            }
        }

        playerList.get(p.getUniqueId()).clearPerks();

        for(OnEquip onEquip : deEquipList){
            onEquip.onDequip(p);
        }
    }

    //--------------------
    //------ANIMATED------
    //--------------------

    public static AnimatedHeldRig getAnimatedRig(Player p) {
        return playerList.getOrDefault(p.getUniqueId(), new PlayerData(p.getUniqueId())).getHeldAnimatedRig();
    }

    public static void setAnimatedRig(Player p, AnimatedHeldRig animatedHeldRig) {
        playerList.putIfAbsent(p.getUniqueId(), new PlayerData(p.getUniqueId()));
        playerList.get(p.getUniqueId()).setHeldAnimatedRig(animatedHeldRig);
    }

    public static void removeAnimatedRig(Player p) {
        if(getAnimatedRig(p) == null) return; //Safety
        getAnimatedRig(p).killRig();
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


    //------SUPER-AWESOME-HELD-METHODS!!-------

    public static void applyAnimatedHeldToPlayer(Player p, String itemID){
        CustomItem item = ItemManager.getItemByID(itemID);
        if(item instanceof CustomAnimatedItem customAnimatedItem){
            applyAnimatedHeldToPlayer(p, customAnimatedItem);
        }
    }

    public static void applyAnimatedHeldToPlayer(Player p, CustomAnimatedItem customAnimatedItem){

        if(getAnimatedRig(p) != null){
            getAnimatedRig(p).getCustomAnimatedItem().getAnimator(p).removeRig();
        }

        //Remove old gun if exists
        if(getCurrentlyEquippedGun(p) != null){
            getCurrentlyEquippedGun(p).cancelShooting();
            setCurrentlyEquippedGun(p, null);
        }

        //Set new item
        ItemStack item = ItemManager.getItemStack(customAnimatedItem);
        p.getInventory().setItem(p.getInventory().getHeldItemSlot(), item);

        if(customAnimatedItem instanceof Gun){
            Gun newGun = Gun.getGunOffItemStack(item);
            PlayerDataManager.setCurrentlyEquippedGun(p, newGun);
        }

        customAnimatedItem.getAnimator(p).summonRig();
    }





}

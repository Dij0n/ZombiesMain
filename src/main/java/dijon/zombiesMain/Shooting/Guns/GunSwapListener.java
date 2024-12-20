package dijon.zombiesMain.Shooting.Guns;

import dijon.zombiesMain.Data.GameManager;
import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Data.Status;
import dijon.zombiesMain.Shooting.Guns.BaseGuns.BaseGuns;
import dijon.zombiesMain.Templates.BasicListener;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class GunSwapListener extends BasicListener {

    public GunSwapListener(ZombiesMain plugin, GameManager gameManager) {
        super(plugin, gameManager);
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onGunSwapTo(PlayerItemHeldEvent e) {

        gameManager.getPlayerDataManager().setStatus(e.getPlayer(), Status.IDLE);
        gameManager.getShootingManager().cancelShooting(e.getPlayer().getUniqueId());

        ItemStack item = e.getPlayer().getInventory().getItem(e.getNewSlot());

        if (item == null){
            gameManager.getPlayerDataManager().setCurrentlyEquipped(e.getPlayer(), null);
            return;
        }

        if(!Gun.isGun(item)){
            gameManager.getPlayerDataManager().setCurrentlyEquipped(e.getPlayer(), null);
            return;
        }


//        DEBUG STATEMENT
//
//        if(gameManager.getPlayerDataManager().getCurrentlyEquipped(e.getPlayer()) == null){
//            Bukkit.getLogger().info("Switch to. Current gun null");
//        }else{
//            Bukkit.getLogger().info("Switch to. Current gun:" + gameManager.getPlayerDataManager().getCurrentlyEquipped(e.getPlayer()).getGunId());
//        }


        Gun gun = getGunOffItemStack(item);

        gameManager.getPlayerDataManager().setCurrentlyEquipped(e.getPlayer(), gun);
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onGunSwapFrom(PlayerItemHeldEvent e) {

        ItemStack item = e.getPlayer().getInventory().getItem(e.getPreviousSlot());

        if (item == null) return;
        if(gameManager.getPlayerDataManager().getCurrentlyEquipped(e.getPlayer()) == null) return;

        if(!Gun.isGun(item)) return;

        int newClipAmmo = gameManager.getPlayerDataManager().getCurrentlyEquipped(e.getPlayer()).getClipAmmo();
        int newReserveAmmo = gameManager.getPlayerDataManager().getCurrentlyEquipped(e.getPlayer()).getReserveAmmo();

//        Bukkit.getLogger().info("Switch from. Current gun:" + gameManager.getPlayerDataManager().getCurrentlyEquipped(e.getPlayer()).getGunId());

        ItemMeta meta = item.getItemMeta();
        meta.getPersistentDataContainer().set(Keys.CLIP.key(), PersistentDataType.INTEGER, newClipAmmo);
        meta.getPersistentDataContainer().set(Keys.RESERVE.key(), PersistentDataType.INTEGER, newReserveAmmo);

//        Bukkit.getLogger().info("Setting Clip: " + meta.getPersistentDataContainer().get(Keys.CLIP.key(), PersistentDataType.INTEGER).intValue());
//        Bukkit.getLogger().info("Setting Resv: " + meta.getPersistentDataContainer().get(Keys.RESERVE.key(), PersistentDataType.INTEGER).intValue());

        item.setItemMeta(meta);

    }


    //--------------------------HELPERS--------------------------

    private Gun getGunOffItemStack(ItemStack itemStack) {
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

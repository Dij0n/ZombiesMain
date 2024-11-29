package dijon.zombiesMain.Guns;

import dijon.zombiesMain.Data.GameManager;
import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Guns.BaseGuns.BaseGuns;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class GunListener implements Listener {

    GameManager gameManager = GameManager.instance;

    @EventHandler
    public void onGunSwapTo(PlayerItemHeldEvent e) {

        ItemStack item = e.getPlayer().getInventory().getItem(e.getNewSlot());

        if (item == null){
            gameManager.getPlayerDataManager().setCurrentlyEquipped(e.getPlayer(), null);
            return;
        }

        if(!isGun(item)){
            gameManager.getPlayerDataManager().setCurrentlyEquipped(e.getPlayer(), null);
            return;
        }

        Gun gun = getGunOffItemStack(item);

        gameManager.getPlayerDataManager().setCurrentlyEquipped(e.getPlayer(), gun);
    }

    @EventHandler
    public void onGunSwapFrom(PlayerItemHeldEvent e) {

        ItemStack item = e.getPlayer().getInventory().getItem(e.getPreviousSlot());

        if (item == null) return;

        if(!isGun(item)) return;


        int newClipAmmo = gameManager.getPlayerDataManager().getCurrentlyEquipped(e.getPlayer()).getClipAmmo();
        int newReserveAmmo = gameManager.getPlayerDataManager().getCurrentlyEquipped(e.getPlayer()).getReserveAmmo();

        ItemMeta meta = item.getItemMeta();
        meta.getPersistentDataContainer().set(Keys.CLIP.key(), PersistentDataType.INTEGER, newClipAmmo);
        meta.getPersistentDataContainer().set(Keys.RESERVE.key(), PersistentDataType.INTEGER, newReserveAmmo);

    }


    //--------------------------HELPERS--------------------------

    private Gun getGunOffItemStack(ItemStack itemStack) {
        if (!isGun(itemStack)) return null;

        String gunID = itemStack.getPersistentDataContainer().get(Keys.GUN.key(), PersistentDataType.STRING);

        Gun gun = new Gun(BaseGuns.getGunByID(gunID).getGun());

        gun.setClipAmmo(itemStack.getPersistentDataContainer().get(Keys.CLIP.key(), PersistentDataType.INTEGER));
        gun.setReserveAmmo(itemStack.getPersistentDataContainer().get(Keys.RESERVE.key(), PersistentDataType.INTEGER));

        return gun;
    }


    private boolean isGun(ItemStack itemStack) {
        if(itemStack == null) return false;
        if (!itemStack.hasItemMeta()) return false;
        return itemStack.getPersistentDataContainer().has(Keys.GUN.key());
    }

}

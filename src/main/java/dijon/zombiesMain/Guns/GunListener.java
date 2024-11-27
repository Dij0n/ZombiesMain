package dijon.zombiesMain.Guns;

import dijon.zombiesMain.Data.GameManager;
import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Guns.BaseGuns.BaseGuns;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.inventory.ItemStack;

public class GunListener implements Listener {

    GameManager gameManager = GameManager.instance;

    @EventHandler
    public void onGunSwap(PlayerItemHeldEvent e) {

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

        //NEED MORE CODE TO RESTORE DATA TO THE ITEM AFTER SWITCHING OFF OF IT
        //NEED MORE CODE TO RESTORE DATA TO THE ITEM AFTER SWITCHING OFF OF IT
        //NEED MORE CODE TO RESTORE DATA TO THE ITEM AFTER SWITCHING OFF OF IT
    }


    //--------------------------HELPERS--------------------------

    private Gun getGunOffItemStack(ItemStack itemStack) {
        if (!isGun(itemStack)) return null;

        Gun gun = new Gun(BaseGuns.getGunByID("GET GUN ID FROM KEYS!!").getGun());

        //SET AMMO AND ALL THAT FROM THE ITEM

        return gun;
    }


    private boolean isGun(ItemStack itemStack) {
        if(itemStack == null) return false;
        if (!itemStack.hasItemMeta()) return false;
        return !itemStack.getPersistentDataContainer().has(Keys.GUN.key());
    }

}

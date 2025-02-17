package dijon.zombiesMain.Items.Guns.Shooting;

import dijon.zombiesMain.Animation.AnimationManager;
import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Data.Status;
import dijon.zombiesMain.Items.CustomItems.CustomItem;
import dijon.zombiesMain.Items.CustomItems.CustomItemListener;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Items.ItemManager;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class GunSwapListener implements Listener {

    public GunSwapListener(ZombiesMain plugin) {
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onGunSwapTo(PlayerItemHeldEvent e) {

        PlayerDataManager.setStatus(e.getPlayer(), Status.IDLE);
        if(PlayerDataManager.getCurrentlyEquipped(e.getPlayer()) != null){
            PlayerDataManager.getCurrentlyEquipped(e.getPlayer()).cancelShooting();
        }

        ItemStack item = e.getPlayer().getInventory().getItem(e.getNewSlot());

        if (item == null){
            PlayerDataManager.setCurrentlyEquipped(e.getPlayer(), null);
            return;
        }

        if(!Gun.isGun(item)){
            PlayerDataManager.setCurrentlyEquipped(e.getPlayer(), null);
            return;
        }

        Gun gun = Gun.getGunOffItemStack(item);

        PlayerDataManager.setCurrentlyEquipped(e.getPlayer(), gun);

        gun.playUnholsterSound(e.getPlayer());
        AnimationManager.summonRig(e.getPlayer(), gun);
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onGunSwapFrom(PlayerItemHeldEvent e) {

        ItemStack item = e.getPlayer().getInventory().getItem(e.getPreviousSlot());

        if (item == null) return;
        if(PlayerDataManager.getCurrentlyEquipped(e.getPlayer()) == null) return;

        if(!Gun.isGun(item)) return;

        int newClipAmmo = PlayerDataManager.getCurrentlyEquipped(e.getPlayer()).getClipAmmo();
        int newReserveAmmo = PlayerDataManager.getCurrentlyEquipped(e.getPlayer()).getReserveAmmo();

        ItemMeta meta = item.getItemMeta();
        meta.getPersistentDataContainer().set(Keys.CLIP.key(), PersistentDataType.INTEGER, newClipAmmo);
        meta.getPersistentDataContainer().set(Keys.RESERVE.key(), PersistentDataType.INTEGER, newReserveAmmo);

        item.setItemMeta(meta);

        PlayerDataManager.getCurrentlyEquipped(e.getPlayer()).playUnholsterSound(e.getPlayer());
        AnimationManager.removeRig(e.getPlayer(), PlayerDataManager.getCurrentlyEquipped(e.getPlayer()));

    }


}

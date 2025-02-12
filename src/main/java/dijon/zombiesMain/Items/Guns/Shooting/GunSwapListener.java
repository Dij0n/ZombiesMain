package dijon.zombiesMain.Items.Guns.Shooting;

import dijon.zombiesMain.Animation.AnimationManager;
import dijon.zombiesMain.Data.GameManager;
import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Data.Status;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Templates.BasicListener;
import dijon.zombiesMain.ZombiesMain;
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
        if(gameManager.getPlayerDataManager().getCurrentlyEquipped(e.getPlayer()) != null){
            gameManager.getPlayerDataManager().getCurrentlyEquipped(e.getPlayer()).cancelShooting();
        }

        ItemStack item = e.getPlayer().getInventory().getItem(e.getNewSlot());

        if (item == null){
            gameManager.getPlayerDataManager().setCurrentlyEquipped(e.getPlayer(), null);
            return;
        }

        if(!Gun.isGun(item)){
            gameManager.getPlayerDataManager().setCurrentlyEquipped(e.getPlayer(), null);
            return;
        }

        Gun gun = Gun.getGunOffItemStack(item);

        gameManager.getPlayerDataManager().setCurrentlyEquipped(e.getPlayer(), gun);

        AnimationManager.summonRig(e.getPlayer(), gun);
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onGunSwapFrom(PlayerItemHeldEvent e) {

        ItemStack item = e.getPlayer().getInventory().getItem(e.getPreviousSlot());

        if (item == null) return;
        if(gameManager.getPlayerDataManager().getCurrentlyEquipped(e.getPlayer()) == null) return;

        if(!Gun.isGun(item)) return;

        int newClipAmmo = gameManager.getPlayerDataManager().getCurrentlyEquipped(e.getPlayer()).getClipAmmo();
        int newReserveAmmo = gameManager.getPlayerDataManager().getCurrentlyEquipped(e.getPlayer()).getReserveAmmo();

        ItemMeta meta = item.getItemMeta();
        meta.getPersistentDataContainer().set(Keys.CLIP.key(), PersistentDataType.INTEGER, newClipAmmo);
        meta.getPersistentDataContainer().set(Keys.RESERVE.key(), PersistentDataType.INTEGER, newReserveAmmo);

        item.setItemMeta(meta);

        AnimationManager.removeRig(e.getPlayer(), gameManager.getPlayerDataManager().getCurrentlyEquipped(e.getPlayer()));

    }


}

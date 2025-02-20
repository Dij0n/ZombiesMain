package dijon.zombiesMain.Items.Guns.Shooting;

import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Data.Status;
import dijon.zombiesMain.Items.CustomItems.CustomItem;
import dijon.zombiesMain.Items.CustomItems.Interfaces.Animated;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Items.ItemManager;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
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
    public void onItemSwapTo(PlayerItemHeldEvent e) {

        PlayerDataManager.setStatus(e.getPlayer(), Status.IDLE);
        if(PlayerDataManager.getCurrentlyEquipped(e.getPlayer()) != null){
            PlayerDataManager.getCurrentlyEquipped(e.getPlayer()).cancelShooting();
            PlayerDataManager.setCurrentlyEquipped(e.getPlayer(), null);
        }

        ItemStack item = e.getPlayer().getInventory().getItem(e.getNewSlot());

        if (item == null){
            return;
        }

        if(ItemManager.isCustomItem(item)){
            CustomItem customItem = ItemManager.getItemByItemStack(item);
            if(customItem instanceof Gun){
                onGunSwapTo(item, e.getPlayer());
            }
            if(customItem instanceof Animated animated){
                onAnimatedSwapTo(animated, e.getPlayer());
            }
        }
    }

    private void onGunSwapTo(ItemStack item, Player player){
        Gun gun = Gun.getGunOffItemStack(item);
        PlayerDataManager.setCurrentlyEquipped(player, gun);
        Bukkit.getLogger().info(gun.getPlayer().name().toString());
        gun.playUnholsterSound(player); //Eventually merge this into the animated interface
    }

    private void onAnimatedSwapTo(Animated animated, Player player){
        animated.getAnimator(player).summonRig();
    }


    @EventHandler(priority = EventPriority.LOW)
    public void onItemSwapFrom(PlayerItemHeldEvent e) {

        ItemStack item = e.getPlayer().getInventory().getItem(e.getPreviousSlot());

        if (item == null) return;
        if(PlayerDataManager.getCurrentlyEquipped(e.getPlayer()) == null) return;

        if(ItemManager.isCustomItem(item)){
            CustomItem customItem = ItemManager.getItemByItemStack(item);
            if(customItem instanceof Gun){
                onGunSwapFrom(item, e.getPlayer());
            }
            if(customItem instanceof Animated){
                onAnimatedSwapFrom(e.getPlayer());
            }
        }

    }

    private void onGunSwapFrom(ItemStack item, Player player){
        int newClipAmmo = PlayerDataManager.getCurrentlyEquipped(player).getClipAmmo();
        int newReserveAmmo = PlayerDataManager.getCurrentlyEquipped(player).getReserveAmmo();

        ItemMeta meta = item.getItemMeta();
        meta.getPersistentDataContainer().set(Keys.CLIP.key(), PersistentDataType.INTEGER, newClipAmmo);
        meta.getPersistentDataContainer().set(Keys.RESERVE.key(), PersistentDataType.INTEGER, newReserveAmmo);

        item.setItemMeta(meta);
        PlayerDataManager.getCurrentlyEquipped(player).playUnholsterSound(player);
    }

    private void onAnimatedSwapFrom(Player player){
        if(PlayerDataManager.getAnimatedRig(player) == null) return;
        PlayerDataManager.getAnimatedRig(player).killRig();
        PlayerDataManager.removeAnimatedRig(player);
    }


}

package dijon.zombiesMain.Items.CustomItems;

import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Data.Status;
import dijon.zombiesMain.Items.CustomItems.Interfaces.Clickable;
import dijon.zombiesMain.Items.CustomItems.Interfaces.Crouchable;
import dijon.zombiesMain.Items.CustomItems.Templates.CustomAnimatedItem;
import dijon.zombiesMain.Items.CustomItems.Templates.CustomItem;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.Items.ItemManager;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.event.player.PlayerToggleSprintEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class CustomItemListener implements Listener {

    public CustomItemListener(ZombiesMain plugin){
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void detectClick(PlayerInteractEvent e) {

        if(e.getHand() == null) return;
        if(!e.getHand().equals(EquipmentSlot.HAND)) return;

        ItemStack item = e.getPlayer().getInventory().getItemInMainHand();

        if (ItemManager.isCustomItem(item)) {
            CustomItem customItem = ItemManager.getItemByItemStack(item);
            if(customItem instanceof Clickable clickable){
                if(e.getAction().isRightClick()) clickable.onRightClick(e);
                if(e.getAction().isLeftClick()) clickable.onLeftClick(e);
            }
        }
    }

    @EventHandler
    public void detectCrouch(PlayerToggleSneakEvent e) {
        ItemStack item = e.getPlayer().getInventory().getItemInMainHand();
        if (ItemManager.isCustomItem(item)) {
            CustomItem customItem = ItemManager.getItemByItemStack(item);
            if(customItem instanceof Crouchable crouchable){
                if(e.isSneaking()) crouchable.onCrouch(e);
                else crouchable.onUncrouch(e);
            }
        }
    }

    //TODO
    // Why are these two different listeners? can't we just make one method that does them in order?
    // Ex.

//    @EventHandler
//    public void onItemSwap(PlayerItemHeldEvent e){
//        onItemSwapFrom(e);
//        onItemSwapTo(e);
//    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onItemSwapTo(PlayerItemHeldEvent e) {

        PlayerDataManager.setStatus(e.getPlayer(), Status.IDLE);
        if(PlayerDataManager.getCurrentlyEquippedGun(e.getPlayer()) != null){
            PlayerDataManager.getCurrentlyEquippedGun(e.getPlayer()).cancelShooting();
            PlayerDataManager.setCurrentlyEquippedGun(e.getPlayer(), null);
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
            if(customItem instanceof CustomAnimatedItem animated){
                onAnimatedSwapTo(animated, e.getPlayer());
            }
        }
    }

    private void onGunSwapTo(ItemStack item, Player player){
        Gun gun = Gun.getGunOffItemStack(item);
        PlayerDataManager.setCurrentlyEquippedGun(player, gun);
    }

    private void onAnimatedSwapTo(CustomAnimatedItem animated, Player player){
        animated.getAnimator(player).summonRig();
    }


    @EventHandler(priority = EventPriority.LOW)
    public void onItemSwapFrom(PlayerItemHeldEvent e) {

        ItemStack item = e.getPlayer().getInventory().getItem(e.getPreviousSlot());

        if (item == null) return;
        if(PlayerDataManager.getCurrentlyEquippedGun(e.getPlayer()) == null) return;

        if(ItemManager.isCustomItem(item)){
            CustomItem customItem = ItemManager.getItemByItemStack(item);
            if(customItem instanceof Gun){
                onGunSwapFrom(item, e.getPlayer());
            }
            if(customItem instanceof CustomAnimatedItem animated){
                onAnimatedSwapFrom(e.getPlayer(), animated);
            }
        }

    }

    private void onGunSwapFrom(ItemStack item, Player player){
        int newClipAmmo = PlayerDataManager.getCurrentlyEquippedGun(player).getClipAmmo();
        int newReserveAmmo = PlayerDataManager.getCurrentlyEquippedGun(player).getReserveAmmo();

        ItemMeta meta = item.getItemMeta();
        meta.getPersistentDataContainer().set(Keys.CLIP.key(), PersistentDataType.INTEGER, newClipAmmo);
        meta.getPersistentDataContainer().set(Keys.RESERVE.key(), PersistentDataType.INTEGER, newReserveAmmo);

        item.setItemMeta(meta);
    }

    private void onAnimatedSwapFrom(Player player, CustomAnimatedItem animated){
        animated.getAnimator(player).removeRig();
    }

    @EventHandler
    public void onRun(PlayerToggleSprintEvent e){

        if(PlayerDataManager.getCurrentlyEquippedGun(e.getPlayer()) == null) return;

        if(e.getPlayer().isSprinting()){
            PlayerDataManager.getCurrentlyEquippedGun(e.getPlayer()).getAnimator(e.getPlayer()).stopRunningAnimation();
        }else{
            PlayerDataManager.getCurrentlyEquippedGun(e.getPlayer()).getAnimator(e.getPlayer()).startRunningAnimation();
        }



    }

}

package dijon.zombiesMain.Items;

import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Items.CustomItems.Templates.CustomAnimatedItem;
import dijon.zombiesMain.Items.CustomItems.Templates.CustomItem;
import dijon.zombiesMain.Items.Guns.*;
import dijon.zombiesMain.Items.Guns.Colt.*;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.HashMap;

public class ItemManager {

    public static final HashMap<String, CustomItem> itemList = new HashMap<>();

    public static void initializeItemList(){
        itemList.put("ak19", new Ak19());
        itemList.put("colt", new Colt());
        itemList.put("olympia", new Olympia());
        itemList.put("revolver", new Revolver());
        itemList.put("raygun", new RayGun());
        itemList.put("m14", new M14());

        itemList.put("colt_red", new RedColt());
        itemList.put("colt_orange", new OrangeColt());
        itemList.put("colt_yellow", new YellowColt());
        itemList.put("colt_green", new GreenColt());
        itemList.put("colt_blue", new BlueColt());
        itemList.put("colt_purple", new PurpleColt());
        itemList.put("colt_pink", new PinkColt());
    }

    public static boolean isCustomItem(ItemStack itemStack){
        if(itemStack == null) return false;
        if (!itemStack.hasItemMeta()) return false;
        return itemStack.getPersistentDataContainer().has(Keys.CUSTOMITEM.key());
    }

    public static CustomItem getNewItemInstanceByID(String id){
        try{
            return itemList.getOrDefault(id, new Colt()).getClass().getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static CustomItem getItemByID(String id){
        try{
            return itemList.getOrDefault(id, new Colt());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static CustomItem getItemByItemStack(ItemStack itemStack){
        if(isCustomItem(itemStack)){
            CustomItem customItem = getItemByID(itemStack.getPersistentDataContainer().get(Keys.CUSTOMITEM.key(), PersistentDataType.STRING));
            if(customItem.newInstancePreferred){
                return getNewItemInstanceByID(itemStack.getPersistentDataContainer().get(Keys.CUSTOMITEM.key(), PersistentDataType.STRING));
            }else{
                return customItem;
            }
        }
        return null;
    }

    public static ItemStack getItemStack(CustomItem item){
        ItemStack stack = item.buildItemStack();
        ItemMeta meta = stack.getItemMeta();
        meta.getPersistentDataContainer().set(Keys.CUSTOMITEM.key(), PersistentDataType.STRING, item.getItemID());

        if(item instanceof CustomAnimatedItem animatedItem){
            if(animatedItem.getStaticModelPath() != null){
                meta.setItemModel(animatedItem.getStaticModelPath());
            }
        }

        stack.setItemMeta(meta);



        return stack;

    }

}

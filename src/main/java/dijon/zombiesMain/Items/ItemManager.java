package dijon.zombiesMain.Items;

import dijon.zombiesMain.Data.Keys;
import dijon.zombiesMain.Items.CustomItems.Templates.CustomAnimatedItem;
import dijon.zombiesMain.Items.CustomItems.Templates.CustomItem;
import dijon.zombiesMain.Items.Guns.*;
import dijon.zombiesMain.Items.Guns.Colt.*;
import dijon.zombiesMain.Items.Guns.M14.M14;
import dijon.zombiesMain.Items.Guns.M14.MossM14;
import dijon.zombiesMain.Items.Guns.M14.StrongServiceM14;
import dijon.zombiesMain.Items.Guns.M14.UnmarkedM14;
import dijon.zombiesMain.Items.Guns.RayGun.RayGun;
import dijon.zombiesMain.Items.Guns.RayGun.StrongServiceRayGun;
import dijon.zombiesMain.Items.Guns.RayGun.UnmarkedRayGun;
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
        itemList.put("colt_gore", new GoreColt());
        itemList.put("colt_moss", new MossColt());
        itemList.put("colt_zam", new ZamColt());
        itemList.put("colt_ghast", new GhastColt());
        itemList.put("colt_unmarked", new UnmarkedColt());
        itemList.put("colt_strongservice", new StrongServiceColt());
        itemList.put("colt_frenzy", new FrenzyColt());
        itemList.put("colt_bnb", new BNBColt());

        itemList.put("m14_moss", new MossM14());
        itemList.put("m14_strongservice", new StrongServiceM14());
        itemList.put("m14_unmarked", new UnmarkedM14());

        itemList.put("raygun_strongservice", new StrongServiceRayGun());
        itemList.put("raygun_unmarked", new UnmarkedRayGun());
    }

    public static boolean isCustomItem(ItemStack itemStack){
        if(itemStack == null) return false;
        if (!itemStack.hasItemMeta()) return false;
        return itemStack.getPersistentDataContainer().has(Keys.CUSTOMITEM);
    }

    public static <T extends CustomItem> T getNewItemInstanceByID(String id){
        try{
            return (T) itemList.getOrDefault(id, new Colt()).getClass().getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static <T extends CustomItem> T getItemByID(String id){
        return (T) itemList.getOrDefault(id, new Colt());
    }

    public static CustomItem getItemByItemStack(ItemStack itemStack){
        if(isCustomItem(itemStack)){
            CustomItem customItem = getItemByID(itemStack.getPersistentDataContainer().get(Keys.CUSTOMITEM, PersistentDataType.STRING));
            if(customItem.newInstancePreferred){
                return getNewItemInstanceByID(itemStack.getPersistentDataContainer().get(Keys.CUSTOMITEM, PersistentDataType.STRING));
            }else{
                return customItem;
            }
        }
        return null;
    }

    public static ItemStack getItemStack(CustomItem item){
        ItemStack stack = item.buildItemStack();
        ItemMeta meta = stack.getItemMeta();
        meta.getPersistentDataContainer().set(Keys.CUSTOMITEM, PersistentDataType.STRING, item.getItemID());

        if(item instanceof CustomAnimatedItem animatedItem){
            if(animatedItem.getStaticModelPath() != null){
                meta.setItemModel(animatedItem.getStaticModelPath());
            }
        }

        stack.setItemMeta(meta);



        return stack;

    }

}

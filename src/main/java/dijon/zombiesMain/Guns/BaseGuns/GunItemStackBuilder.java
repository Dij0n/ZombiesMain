package dijon.zombiesMain.Guns.BaseGuns;

import dijon.zombiesMain.Data.Keys;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.security.Key;

public class GunItemStackBuilder {

    public static ItemStack smgBuilder(){
        ItemStack itemStack = new ItemStack(Material.PRISMARINE_SHARD);
        ItemMeta meta = itemStack.getItemMeta();
        meta.getPersistentDataContainer().set(Keys.GUN.key(), PersistentDataType.STRING, BaseGuns.SMG.getGun().getGunId());
        meta.getPersistentDataContainer().set(Keys.CLIP.key(), PersistentDataType.INTEGER, BaseGuns.SMG.getGun().getClipAmmo());
        meta.getPersistentDataContainer().set(Keys.RESERVE.key(), PersistentDataType.INTEGER, BaseGuns.SMG.getGun().getReserveAmmo());
        meta.displayName(Component.text("SMG"));
        itemStack.setItemMeta(meta);
        return itemStack;
    }

}

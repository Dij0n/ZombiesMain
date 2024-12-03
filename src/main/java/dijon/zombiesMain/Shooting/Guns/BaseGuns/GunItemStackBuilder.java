package dijon.zombiesMain.Shooting.Guns.BaseGuns;

import dijon.zombiesMain.Data.Keys;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class GunItemStackBuilder {

    public static ItemStack smgBuilder(){
        return genericBuilder(BaseGuns.SMG);
    }

    public static ItemStack rifleBuilder(){
        return genericBuilder(BaseGuns.RIFLE);
    }

    public static ItemStack shotgunBuilder(){
        return genericBuilder(BaseGuns.SHOTGUN);
    }

    private static ItemStack genericBuilder(BaseGuns gun){
        ItemStack itemStack = new ItemStack(Material.PRISMARINE_SHARD);
        ItemMeta meta = itemStack.getItemMeta();
        meta.getPersistentDataContainer().set(Keys.GUN.key(), PersistentDataType.STRING, gun.getGun().getGunId());
        meta.getPersistentDataContainer().set(Keys.CLIP.key(), PersistentDataType.INTEGER, gun.getGun().getClipAmmo());
        meta.getPersistentDataContainer().set(Keys.RESERVE.key(), PersistentDataType.INTEGER, gun.getGun().getReserveAmmo());
        meta.displayName(Component.text(gun.getGun().getGunId().toUpperCase()));
        itemStack.setItemMeta(meta);
        return itemStack;
    }

}

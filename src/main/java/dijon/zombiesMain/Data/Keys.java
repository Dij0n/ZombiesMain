package dijon.zombiesMain.Data;

import dijon.zombiesMain.ZombiesMain;
import org.bukkit.NamespacedKey;

public enum Keys {

    CUSTOMITEM(new NamespacedKey(ZombiesMain.instance, "CItem")),
    CUSTOM_ENTITY_INTERACTION(new NamespacedKey(ZombiesMain.instance, "CEntityInter")),
    CUSTOM_ENTITY_MOB(new NamespacedKey(ZombiesMain.instance, "CEntityMob")),

    GUN(new NamespacedKey(ZombiesMain.instance, "Gun")),
    CLIP(new NamespacedKey(ZombiesMain.instance, "Clip")),
    RESERVE(new NamespacedKey(ZombiesMain.instance, "Reserve"));

    final NamespacedKey key;

    Keys(NamespacedKey key) {
        this.key = key;
    }

    public NamespacedKey key(){
        return this.key;
    }
}

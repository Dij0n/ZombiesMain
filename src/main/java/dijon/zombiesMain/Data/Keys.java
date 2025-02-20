package dijon.zombiesMain.Data;

import dijon.zombiesMain.ZombiesMain;
import org.bukkit.NamespacedKey;

public enum Keys {

    CUSTOMITEM(new NamespacedKey(ZombiesMain.instance, "CItem")),
    CUSTOMENTITY(new NamespacedKey(ZombiesMain.instance, "CEntity")),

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

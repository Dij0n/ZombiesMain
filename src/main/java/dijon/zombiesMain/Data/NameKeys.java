package dijon.zombiesMain.Data;

import dijon.zombiesMain.ZombiesMain;
import org.bukkit.NamespacedKey;

public enum NameKeys {

    GUN(new NamespacedKey(ZombiesMain.instance, "Gun"));

    final NamespacedKey key;

    NameKeys(NamespacedKey key) {
        this.key = key;
    }

    public NamespacedKey key(){
        return this.key;
    }
}

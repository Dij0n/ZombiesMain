package dijon.zombiesMain;

import dijon.zombiesMain.Data.GameManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class ZombiesMain extends JavaPlugin {


    @Override
    public void onEnable() {
        GameManager.instance = new GameManager(); //Temporary for single games
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}

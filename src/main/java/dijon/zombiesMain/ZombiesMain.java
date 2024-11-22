package dijon.zombiesMain;

import dijon.zombiesMain.Data.GameManager;
import dijon.zombiesMain.Data.Players.PlayerJoinEventHandler;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class ZombiesMain extends JavaPlugin {

    public static ZombiesMain instance;

    @Override
    public void onEnable() {
        instance = this;
        GameManager.instance = new GameManager(); //Temporary for single games


        Bukkit.getPluginManager().registerEvents(new PlayerJoinEventHandler(), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}

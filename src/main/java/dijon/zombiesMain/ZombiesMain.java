package dijon.zombiesMain;

import dijon.zombiesMain.Data.GameManager;
import dijon.zombiesMain.Data.Players.PlayerJoinEventHandler;
import dijon.zombiesMain.Guns.BaseGuns.BaseGuns;
import dijon.zombiesMain.Guns.GunListener;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class ZombiesMain extends JavaPlugin {

    public static ZombiesMain instance;

    @Override
    public void onEnable() {
        instance = this;
        GameManager.instance = new GameManager(); //Temporary for single games

        BaseGuns.initializeGunList();

        Bukkit.getPluginManager().registerEvents(new PlayerJoinEventHandler(), this);
        Bukkit.getPluginManager().registerEvents(new GunListener(), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}

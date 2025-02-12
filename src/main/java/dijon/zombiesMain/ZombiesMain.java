package dijon.zombiesMain;

import dijon.zombiesMain.Animation.ConsoleFilter.ConsoleFilter;
import dijon.zombiesMain.Commands.givegun;
import dijon.zombiesMain.Commands.givegunTC;
import dijon.zombiesMain.Data.GameManager;
import dijon.zombiesMain.Data.Players.PlayerJoinEventHandler;
import dijon.zombiesMain.HUD.HUDDisplay;
import dijon.zombiesMain.Shooting.Guns.BaseGuns.BaseGuns;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class ZombiesMain extends JavaPlugin {

    public static ZombiesMain instance;

    @Override
    public void onEnable() {
        instance = this;
        GameManager.instance = new GameManager(this); //Temporary for single games

        BaseGuns.initializeGunList();
        BaseGuns.initializeItemStacks();

        Bukkit.getPluginManager().registerEvents(new PlayerJoinEventHandler(), this);

        this.getCommand("givegun").setExecutor(new givegun());
        this.getCommand("givegun").setTabCompleter(new givegunTC());

        new TestRunnable().runTaskTimer(this, 0, 1);
        new HUDDisplay(this, GameManager.instance).runTaskTimer(this, 0, 1);

        ConsoleFilter filter = new ConsoleFilter();
        this.getServer().getLogger().setFilter(filter);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}

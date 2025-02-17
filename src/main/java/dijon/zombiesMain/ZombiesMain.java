package dijon.zombiesMain;

import dijon.zombiesMain.Animation.ConsoleFilter.ConsoleFilter;
import dijon.zombiesMain.Commands.givegun;
import dijon.zombiesMain.Commands.givegunTC;
import dijon.zombiesMain.Commands.listentities;
import dijon.zombiesMain.HUD.HUDDisplay;
import dijon.zombiesMain.Items.Guns.Shooting.Shooters.RaycastSets;
import dijon.zombiesMain.Items.ItemManager;
import dijon.zombiesMain.Other.ListenerManager;
import dijon.zombiesMain.Protocol.TestRunnable;
import org.bukkit.plugin.java.JavaPlugin;

public final class ZombiesMain extends JavaPlugin {

    public static ZombiesMain instance;

    @Override
    public void onEnable() {
        instance = this;

        ItemManager.initializeItemList();
        ListenerManager.initializeListeners(this);
        RaycastSets.initialize();




        this.getCommand("givegun").setExecutor(new givegun());
        this.getCommand("givegun").setTabCompleter(new givegunTC());
        this.getCommand("listentities").setExecutor(new listentities());

        new TestRunnable().runTaskTimer(this, 0, 1);
        new HUDDisplay(this).runTaskTimer(this, 0, 1);

        ConsoleFilter filter = new ConsoleFilter();
        this.getServer().getLogger().setFilter(filter);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    //TODO:
    //Rework animation manager
    //Improve HitMarker
}

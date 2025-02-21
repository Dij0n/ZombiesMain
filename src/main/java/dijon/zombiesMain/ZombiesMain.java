package dijon.zombiesMain;

import dijon.zombiesMain.Commands.givegun;
import dijon.zombiesMain.Commands.givegunTC;
import dijon.zombiesMain.Commands.listentities;
import dijon.zombiesMain.Commands.spawnbox;
import dijon.zombiesMain.Entities.EntityManager;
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
        EntityManager.initializeStaticGunModels();




        this.getCommand("givegun").setExecutor(new givegun());
        this.getCommand("givegun").setTabCompleter(new givegunTC());
        this.getCommand("listentities").setExecutor(new listentities());
        this.getCommand("spawnbox").setExecutor(new spawnbox());

        new TestRunnable().runTaskTimer(this, 0, 1);
        new HUDDisplay(this).runTaskTimer(this, 0, 1);

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    //TODO:
    //Rework animation manager
    //Improve HitMarker
}

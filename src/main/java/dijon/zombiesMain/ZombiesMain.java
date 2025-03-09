package dijon.zombiesMain;

import dijon.zombiesMain.Commands.entities.*;
import dijon.zombiesMain.Commands.givegun.givegun;
import dijon.zombiesMain.Commands.givegun.GunGiveDatabase;
import dijon.zombiesMain.Commands.givegun.givegunTC;
import dijon.zombiesMain.Commands.perks.clearperks;
import dijon.zombiesMain.Commands.perks.testcommand;
import dijon.zombiesMain.Data.Perks.Enums.Perk;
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
        GunGiveDatabase.initialize();
        Perk.initializePerkList();


        this.getCommand("givegun").setExecutor(new givegun());
        this.getCommand("givegun").setTabCompleter(new givegunTC());
        this.getCommand("listentities").setExecutor(new listentities());
        this.getCommand("spawnbox").setExecutor(new spawnbox());
        this.getCommand("killnearcustom").setExecutor(new killnearcustom());
        this.getCommand("spawnperk").setExecutor(new spawnperk());
        this.getCommand("spawnperk").setTabCompleter(new spawnperkTC());
        this.getCommand("clearperks").setExecutor(new clearperks());
        this.getCommand("testcommand").setExecutor(new testcommand());

        new TestRunnable().runTaskTimer(this, 0, 1);
        new HUDDisplay().runTaskTimer(this, 0, 1);

    }

    @Override
    public void onDisable() {
        EntityManager.killAllCustomEntities();
    }

    //TODO:
    //Rework animation manager
    //Improve HitMarker
}

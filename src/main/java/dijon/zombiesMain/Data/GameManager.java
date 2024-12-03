package dijon.zombiesMain.Data;

import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Shooting.Guns.GunSwapListener;
import dijon.zombiesMain.Shooting.ADSListener;
import dijon.zombiesMain.Shooting.ReloadListener;
import dijon.zombiesMain.Shooting.ShootingListener;
import dijon.zombiesMain.Shooting.ShootingManager;
import dijon.zombiesMain.ZombiesMain;

public class GameManager {

    public static GameManager instance; //Temporary for single games
    public ZombiesMain plugin;

    public PlayerDataManager playerDataManager;
    public ShootingManager shootingManager;

    public ShootingListener shootingListener;
    public GunSwapListener gunSwapListener;
    public ADSListener adsListener;
    public ReloadListener reloadListener;

    public GameManager(ZombiesMain plugin) {
        instance = this;
        this.plugin = plugin;

        //Managers
        playerDataManager = new PlayerDataManager(this);
        shootingManager = new ShootingManager(this);

        //Listeners
        shootingListener = new ShootingListener(plugin, this);
        gunSwapListener = new GunSwapListener(plugin, this);
        adsListener = new ADSListener(plugin, this);
        reloadListener = new ReloadListener(plugin, this);
    }

    public PlayerDataManager getPlayerDataManager() {
        return playerDataManager;
    }
    public ShootingManager getShootingManager() {
        return shootingManager;
    }
}

package dijon.zombiesMain.Data;

import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Guns.GunSwapListener;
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

    public GameManager(ZombiesMain plugin) {
        instance = this;
        this.plugin = plugin;

        //Managers
        playerDataManager = new PlayerDataManager(this);
        shootingManager = new ShootingManager(this);

        //Listeners
        shootingListener = new ShootingListener(ZombiesMain.instance, this);
        gunSwapListener = new GunSwapListener(ZombiesMain.instance, this);
    }

    public PlayerDataManager getPlayerDataManager() {
        return playerDataManager;
    }
    public ShootingManager getShootingManager() {
        return shootingManager;
    }
}

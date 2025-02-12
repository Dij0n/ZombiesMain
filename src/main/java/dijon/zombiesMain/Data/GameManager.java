package dijon.zombiesMain.Data;

import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Items.CustomItemListener;
import dijon.zombiesMain.Items.Guns.Shooting.*;
import dijon.zombiesMain.Items.Guns.Shooting.GunSwapListener;
import dijon.zombiesMain.ZombiesMain;

public class GameManager {

    public static GameManager instance; //Temporary for single games
    public ZombiesMain plugin;

    public PlayerDataManager playerDataManager;

    public CustomItemListener customItemListener;
    public GunSwapListener gunSwapListener;
    public ADSListener adsListener;
    public ReloadListener reloadListener;
    public InspectListener inspectListener;

    public GameManager(ZombiesMain plugin) {
        instance = this;
        this.plugin = plugin;

        //Managers
        playerDataManager = new PlayerDataManager(this);

        //Listeners
        customItemListener = new CustomItemListener(plugin, this);
        gunSwapListener = new GunSwapListener(plugin, this);
        adsListener = new ADSListener(plugin, this);
        reloadListener = new ReloadListener(plugin, this);
        inspectListener = new InspectListener(plugin, this);
    }

    public PlayerDataManager getPlayerDataManager() {
        return playerDataManager;
    }
}

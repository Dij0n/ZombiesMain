package dijon.zombiesMain.Other;

import dijon.zombiesMain.Animation.Players.PlayerListener;
import dijon.zombiesMain.Data.Players.PlayerJoinEventHandler;
import dijon.zombiesMain.Entities.CustomEntityListener;
import dijon.zombiesMain.Items.CustomItems.CustomItemListener;
import dijon.zombiesMain.Items.Guns.Shooting.InspectListener;
import dijon.zombiesMain.Items.Guns.Shooting.ReloadListener;
import dijon.zombiesMain.ZombiesMain;

public class ListenerManager {

    public ZombiesMain plugin;

    public static PlayerJoinEventHandler playerJoinEventHandler;
    public static CustomItemListener customItemListener;
    public static ReloadListener reloadListener;
    public static InspectListener inspectListener;
    public static CustomEntityListener customEntityListener;
    public static PlayerListener playerListener;

    public static void initializeListeners(ZombiesMain plugin){
        playerJoinEventHandler = new PlayerJoinEventHandler(plugin);
        customItemListener = new CustomItemListener(plugin);
        reloadListener = new ReloadListener(plugin);
        inspectListener = new InspectListener(plugin);
        customEntityListener = new CustomEntityListener(plugin);
        playerListener = new PlayerListener(plugin);

    }
}

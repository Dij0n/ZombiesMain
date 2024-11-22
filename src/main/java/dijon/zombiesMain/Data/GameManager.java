package dijon.zombiesMain.Data;

import dijon.zombiesMain.Data.Players.PlayerDataManager;

public class GameManager {

    public static GameManager instance; //Temporary for single games

    public PlayerDataManager playerDataManager;

    public GameManager() {
        instance = this;
        playerDataManager = new PlayerDataManager(this);
    }

    public PlayerDataManager getPlayerDataManager() {
        return playerDataManager;
    }
}

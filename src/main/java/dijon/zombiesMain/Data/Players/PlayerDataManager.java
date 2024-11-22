package dijon.zombiesMain.Data.Players;

import dijon.zombiesMain.Data.GameManager;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.UUID;

public class PlayerDataManager {

    private final HashMap<UUID, PlayerData> playerList = new HashMap<>();
    GameManager gameManager;

    public PlayerDataManager(GameManager gameManager){
        this.gameManager = gameManager;
    }

    public void registerPlayer(UUID uuid) {
        if (playerList.containsKey(uuid)) return;
        playerList.put(uuid, new PlayerData(uuid));
    }



    //------POINTS------
    public void increasePoints(Player p, int points){
        if(playerList.containsKey(p.getUniqueId())){
            playerList.get(p.getUniqueId()).incPoints(points);
        }else{
            PlayerData pd = new PlayerData(p.getUniqueId());
            playerList.put(p.getUniqueId(), pd);
        }
    }
    public void decreasePoints(Player p, int points){
        if(playerList.containsKey(p.getUniqueId())){
            playerList.get(p.getUniqueId()).decPoints(points);
        }else{
            PlayerData pd = new PlayerData(p.getUniqueId());
            playerList.put(p.getUniqueId(), pd);
        }
    }
    public int getPoints(Player p){
        if(playerList.containsKey(p.getUniqueId())){
            return playerList.get(p.getUniqueId()).getPoints();
        }else{
            PlayerData pd = new PlayerData(p.getUniqueId());
            playerList.put(p.getUniqueId(), pd);
            return 0;
        }
    }





}

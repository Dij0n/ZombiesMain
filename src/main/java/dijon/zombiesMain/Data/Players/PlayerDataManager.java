package dijon.zombiesMain.Data.Players;

import dijon.zombiesMain.Data.GameManager;
import dijon.zombiesMain.Data.Status;
import dijon.zombiesMain.Shooting.Guns.Gun;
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


    //------GUN------
    public Gun getCurrentlyEquipped(Player p) {
        if(playerList.containsKey(p.getUniqueId())){
            return playerList.get(p.getUniqueId()).getCurrentlyEquipped();
        }else{
            PlayerData pd = new PlayerData(p.getUniqueId());
            playerList.put(p.getUniqueId(), pd);
            return null;
        }
    }
    public void setCurrentlyEquipped(Player p, Gun currentlyEquipped) {
        if(playerList.containsKey(p.getUniqueId())){
            playerList.get(p.getUniqueId()).setCurrentlyEquipped(currentlyEquipped);
        }else{
            PlayerData pd = new PlayerData(p.getUniqueId());
            playerList.put(p.getUniqueId(), pd);
        }
    }

    //------STATUS------
    public Status getStatus(Player p) {
        if(playerList.containsKey(p.getUniqueId())){
            return playerList.get(p.getUniqueId()).getStatus();
        }else{
            PlayerData pd = new PlayerData(p.getUniqueId());
            playerList.put(p.getUniqueId(), pd);
            return null;
        }
    }
    public void setStatus(Player p, Status status) {
        if(playerList.containsKey(p.getUniqueId())){
            playerList.get(p.getUniqueId()).setStatus(status);
        }else{
            PlayerData pd = new PlayerData(p.getUniqueId());
            playerList.put(p.getUniqueId(), pd);
        }
    }





}

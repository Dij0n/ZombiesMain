package dijon.zombiesMain.Data.Players;

import dijon.zombiesMain.Data.GlobalManager;
import dijon.zombiesMain.Data.Status;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.UUID;

public class PlayerDataManager {

    private final HashMap<UUID, PlayerData> playerList = new HashMap<>();
    GlobalManager globalManager;

    public PlayerDataManager(GlobalManager globalManager){
        this.globalManager = globalManager;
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
        return playerList.getOrDefault(p.getUniqueId(), new PlayerData(p.getUniqueId())).getCurrentlyEquipped();
    }

    public void setCurrentlyEquipped(Player p, Gun currentlyEquipped) {
        playerList.putIfAbsent(p.getUniqueId(), new PlayerData(p.getUniqueId()));
        if(currentlyEquipped != null) currentlyEquipped.setPlayer(p);
        playerList.get(p.getUniqueId()).setCurrentlyEquipped(currentlyEquipped);
    }

    //------STATUS------
    public Status getStatus(Player p) {
        return playerList.getOrDefault(p.getUniqueId(), new PlayerData(p.getUniqueId())).getStatus();
    }
    public void setStatus(Player p, Status status) {
        playerList.putIfAbsent(p.getUniqueId(), new PlayerData(p.getUniqueId()));
        playerList.get(p.getUniqueId()).setStatus(status);
    }





}

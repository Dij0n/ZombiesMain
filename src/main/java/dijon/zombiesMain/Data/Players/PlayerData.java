package dijon.zombiesMain.Data.Players;

import dijon.zombiesMain.Animation.AnimatedRigExtensions.AnimatedHeldRig;
import dijon.zombiesMain.Animation.Players.PlayerModel;
import dijon.zombiesMain.Data.Perks.Enums.Perk;
import dijon.zombiesMain.Data.Status;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class PlayerData {

    UUID uuid;
    int points;
    Status status;
    List<Perk> perks;

    public PlayerData(UUID uuid){
        status = Status.IDLE;
        this.uuid = uuid;
        points = 0;
        perks = new ArrayList<>();
    }

    //GETTER SETTER HELL

    public int getPoints() {
        return points;
    }
    public void incPoints(int points) {
        this.points += points;
    }
    public void decPoints(int points) {
        this.points -= points;
    }

    public Status getStatus() {
        return status;
    }
    public void setStatus(Status status) {
        this.status = status;
    }

    public List<Perk> getPerks(){
        return perks;
    }

    public void addPerk(Perk perk){
        perks.add(perk);
    }

    public void removePerk(Perk perk){
        perks.remove(perk);
    }

    public void clearPerks(){
        perks.clear();
    }
}

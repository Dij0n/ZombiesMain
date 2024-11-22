package dijon.zombiesMain.Data.Players;

import dijon.zombiesMain.Guns.Gun;

import java.util.UUID;

public class PlayerData {

    Gun currentlyEquipped;
    UUID uuid;
    int points;

    public PlayerData(UUID uuid){
        currentlyEquipped = null;
        this.uuid = uuid;
        points = 0;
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

    public Gun getCurrentlyEquipped() {
        return currentlyEquipped;
    }
    public void setCurrentlyEquipped(Gun currentlyEquipped) {
        this.currentlyEquipped = currentlyEquipped;
    }
}

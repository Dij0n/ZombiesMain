package dijon.zombiesMain.Data.Players;

import dijon.zombiesMain.Animation.AnimatedHeldRig;
import dijon.zombiesMain.Data.Status;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;

import java.util.UUID;

public class PlayerData {

    Gun currentlyEquipped;
    AnimatedHeldRig heldAnimatedRig;
    UUID uuid;
    int points;
    Status status;


    public PlayerData(UUID uuid){
        currentlyEquipped = null;
        heldAnimatedRig = null;
        status = Status.IDLE;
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
    public Status getStatus() {
        return status;
    }
    public void setStatus(Status status) {
        this.status = status;
    }

    public AnimatedHeldRig getHeldAnimatedRig() {
        return heldAnimatedRig;
    }
    public void setHeldAnimatedRig(AnimatedHeldRig heldAnimatedRig) {
        this.heldAnimatedRig = heldAnimatedRig;
    }
}

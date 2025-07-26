package dijon.zombiesMain.Animation;

import dijon.zombiesMain.Animation.AnimatedRigExtensions.AnimatedHeldRig;
import dijon.zombiesMain.Animation.Players.PlayerModel;
import dijon.zombiesMain.Animation.Players.PlayerModelRunnable;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.entity.Player;

import java.util.Collection;
import java.util.HashMap;
import java.util.UUID;

public class AnimationManager {

    public static final HashMap<UUID, AnimatedHeldRig> playerHeldRigList = new HashMap<>();
    public static final HashMap<UUID, PlayerModel> playerModelRigList = new HashMap<>();
    public static final PlayerModelRunnable playerModelRunnable = new PlayerModelRunnable();

    public static void initialize(){
        playerModelRunnable.runTaskTimer(ZombiesMain.instance, 0, 1);
    }
    //--------------
    //PLAYER MODELS
    //--------------

    public static PlayerModel getPlayerModel(Player p) {
        return playerModelRigList.get(p.getUniqueId());
    }

    public static void setPlayerModel(Player p, PlayerModel playerModel) {
        if(getPlayerModel(p) != null) removePlayerModel(p);
        playerModelRigList.put(p.getUniqueId(), playerModel);
    }

    public static void removePlayerModel(Player p) {
        if(getPlayerModel(p) == null) return; //Safety
        getPlayerModel(p).remove();
        playerModelRigList.remove(p.getUniqueId());
    }

    public static void playLegsAnimation(Player p, String animation){
        getPlayerModel(p).playLegsAnimation(animation);
    }

    public static void playTorsoAnimation(Player p, String animation){
        getPlayerModel(p).playTorsoAnimation(animation);
    }

    public static void playHeadAnimation(Player p, String animation){
        getPlayerModel(p).playHeadAnimation(animation);
    }

    public static void playPlayerAnimation(Player p, String animation){
        getPlayerModel(p).playHeadAnimation(animation);
        getPlayerModel(p).playTorsoAnimation(animation);
        getPlayerModel(p).playLegsAnimation(animation);
    }



    //--------------
    //HELD RIGS
    //--------------

    public static AnimatedHeldRig getAnimatedHeldRig(Player p) {
        return playerHeldRigList.get(p.getUniqueId());
    }

    public static void setAnimatedHeldRig(Player p, AnimatedHeldRig animatedHeldRig) {
        playerHeldRigList.put(p.getUniqueId(), animatedHeldRig);
    }

    public static void removeAnimatedHeldRig(Player p) {
        if(getAnimatedHeldRig(p) == null) return; //Safety
        getAnimatedHeldRig(p).killRig();
        playerHeldRigList.remove(p.getUniqueId());
    }

    //--------------
    //GETTERS
    //--------------

    public static Collection<PlayerModel> getAllPlayerModels(){
        return playerModelRigList.values();
    }


}

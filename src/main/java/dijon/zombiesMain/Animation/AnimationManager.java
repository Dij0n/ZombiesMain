package dijon.zombiesMain.Animation;

import dijon.zombiesMain.Data.GameManager;
import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Shooting.Guns.Gun;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;

import javax.print.DocFlavor;
import java.util.HashMap;
import java.util.UUID;

public class AnimationManager {

    public static final HashMap<UUID, AnimationStatus> playerAnimationMap = new HashMap<>();

    public static void summonRig(Player player, Gun gun){

        if(playerAnimationMap.containsKey(player.getUniqueId())) return;

        AnimationCommands.summonRig(player, gun.getAnimationID());
        for(Entity e : player.getNearbyEntities(1, 1, 1)){
            if(e instanceof ItemDisplay && e.getScoreboardTags().contains("aj." + gun.getAnimationID() + ".root")){
                e.addScoreboardTag(player.getUniqueId().toString());
                player.addPassenger(e);
            }
        }

        playerAnimationMap.put(player.getUniqueId(), AnimationStatus.NONE);
        AnimationCommands.startUnHolster(player, gun.getAnimationID());

        long unHolsterTime = (long) (gun.getAnimationTimes().getUnholsterTime() * 20);

        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{

            //Checks to make sure you're still holding the gun
            if(GameManager.instance.getPlayerDataManager().getCurrentlyEquipped(player) == null) return;
            if(!GameManager.instance.getPlayerDataManager().getCurrentlyEquipped(player).getGunId().equals(gun.getGunId())) return;

            AnimationCommands.stopUnHolster(player, gun.getAnimationID());
            startIdleAnimation(player, gun);
        }, unHolsterTime);
    }
    public static void removeRig(Player player, Gun gun){

        if(!playerAnimationMap.containsKey(player.getUniqueId())) return;
        if(player.getPassengers().isEmpty()) return;

        AnimationCommands.removeRig(player, gun.getAnimationID());
        playerAnimationMap.remove(player.getUniqueId());
    }

    public static void startIdleAnimation(Player player, Gun gun){

        if(!playerAnimationMap.containsKey(player.getUniqueId())) return;
        if(playerAnimationMap.get(player.getUniqueId()).equals(AnimationStatus.IDLE)) return;
        if(player.getPassengers().isEmpty()) return;

        stopCurrent(player, gun);

        if(player.isSneaking()){
            AnimationCommands.startScopeIdle(player, gun.getAnimationID());
        }else{
            AnimationCommands.startIdle(player, gun.getAnimationID());
        }

        playerAnimationMap.put(player.getUniqueId(), AnimationStatus.IDLE);
    }

    public static void startShootingAnimation(Player player, Gun gun){

        if(!playerAnimationMap.containsKey(player.getUniqueId())) return;
        //if(playerAnimationMap.get(player.getUniqueId()).equals(AnimationStatus.SHOOTING)) return; Shooting can be exempt because it looks cool
        if(player.getPassengers().isEmpty()) return;

        stopCurrent(player, gun);

        if(player.isSneaking()){
            AnimationCommands.startScopeShoot(player, gun.getAnimationID());
        }else{
            AnimationCommands.startShooting(player, gun.getAnimationID());
        }

        playerAnimationMap.put(player.getUniqueId(), AnimationStatus.SHOOTING);
    }

    public static void startReloadAnimation(Player player, Gun gun){

        if(!playerAnimationMap.containsKey(player.getUniqueId())) return;
        if(playerAnimationMap.get(player.getUniqueId()).equals(AnimationStatus.RELOADING)) return;
        if(player.getPassengers().isEmpty()) return;

        stopCurrent(player, gun);

        AnimationCommands.startReloading(player, gun.getAnimationID());
        playerAnimationMap.put(player.getUniqueId(), AnimationStatus.RELOADING);
    }

    public static void startInspectAnimation(Player player, Gun gun){

        if(!playerAnimationMap.containsKey(player.getUniqueId())) return;
        if(playerAnimationMap.get(player.getUniqueId()).equals(AnimationStatus.INSPECTING)) return;
        if(player.getPassengers().isEmpty()) return;

        stopCurrent(player, gun);

        AnimationCommands.startInspecting(player, gun.getAnimationID());
        playerAnimationMap.put(player.getUniqueId(), AnimationStatus.INSPECTING);
    }

    public static void startScoping(Player player, Gun gun){

        if(!playerAnimationMap.containsKey(player.getUniqueId())) return;
        if(playerAnimationMap.get(player.getUniqueId()).equals(AnimationStatus.RELOADING)) return;
        if(playerAnimationMap.get(player.getUniqueId()).equals(AnimationStatus.INSPECTING)) return;
        if(player.getPassengers().isEmpty()) return;

        stopEverything(player, gun);

        AnimationCommands.startScopeIn(player, gun.getAnimationID());

        long scopeInTime = (long) gun.getAnimationTimes().getScopeInTime() * 20;

        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{
            if(playerAnimationMap.get(player.getUniqueId()).equals(AnimationStatus.SHOOTING)) return;
            if(!player.isSneaking()) return;
            stopEverything(player, gun);
            AnimationCommands.startScopeIdle(player, gun.getAnimationID());
        }, scopeInTime);
    }

    public static void stopScoping(Player player, Gun gun){

        if(!playerAnimationMap.containsKey(player.getUniqueId())) return;
        if(playerAnimationMap.get(player.getUniqueId()).equals(AnimationStatus.RELOADING)) return;
        if(playerAnimationMap.get(player.getUniqueId()).equals(AnimationStatus.INSPECTING)) return;
        if(player.getPassengers().isEmpty()) return;

        stopEverything(player, gun);

        AnimationCommands.startScopeOut(player, gun.getAnimationID());

        long scopeOutTime = (long) gun.getAnimationTimes().getScopeOutTime() * 20;

        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{
            if(player.isSneaking()) return;
            stopEverything(player, gun);
            AnimationCommands.startIdle(player, gun.getAnimationID());
        }, scopeOutTime);
    }

    public static AnimationStatus getCurrentAnimationStatus(Player player){
        return playerAnimationMap.get(player.getUniqueId());
    }

    private static void stopEverything(Player player, Gun gun){
        AnimationCommands.stopIdle(player, gun.getAnimationID());
        AnimationCommands.stopShooting(player, gun.getAnimationID());
        AnimationCommands.stopInspecting(player, gun.getAnimationID());
        AnimationCommands.stopReloading(player, gun.getAnimationID());
        AnimationCommands.stopScopeIn(player, gun.getAnimationID());
        AnimationCommands.stopScopeOut(player, gun.getAnimationID());
        AnimationCommands.stopScopeIdle(player, gun.getAnimationID());
        AnimationCommands.stopScopeShoot(player, gun.getAnimationID());
    }

    private static void stopCurrent(Player player, Gun gun){
        switch (playerAnimationMap.get(player.getUniqueId())){
            case IDLE -> {
                AnimationCommands.stopIdle(player, gun.getAnimationID());
                AnimationCommands.stopScopeIdle(player, gun.getAnimationID());
            }
            case SHOOTING -> {
                AnimationCommands.stopShooting(player, gun.getAnimationID());
                AnimationCommands.stopScopeShoot(player, gun.getAnimationID());
            }
            case INSPECTING -> {
                AnimationCommands.stopInspecting(player, gun.getAnimationID());
            }
            case RELOADING -> {
                AnimationCommands.stopReloading(player, gun.getAnimationID());
            }
        }
        AnimationCommands.stopScopeIn(player, gun.getAnimationID());
        AnimationCommands.stopScopeOut(player, gun.getAnimationID());
    }



}

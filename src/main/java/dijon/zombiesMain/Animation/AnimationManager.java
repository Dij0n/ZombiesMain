package dijon.zombiesMain.Animation;

import dijon.zombiesMain.Shooting.Guns.Gun;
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
        startIdleAnimation(player, gun);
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

        stopEverything(player, gun);

        AnimationCommands.startIdle(player, gun.getAnimationID());
        playerAnimationMap.put(player.getUniqueId(), AnimationStatus.IDLE);
    }

    public static void startShootingAnimation(Player player, Gun gun){

        if(!playerAnimationMap.containsKey(player.getUniqueId())) return;
        //if(playerAnimationMap.get(player.getUniqueId()).equals(AnimationStatus.SHOOTING)) return; Shooting can be exempt because it looks cool
        if(player.getPassengers().isEmpty()) return;

        stopEverything(player, gun);

        AnimationCommands.startShooting(player, gun.getAnimationID());
        playerAnimationMap.put(player.getUniqueId(), AnimationStatus.SHOOTING);
    }

    public static void startInspectAnimation(Player player, Gun gun){

        if(!playerAnimationMap.containsKey(player.getUniqueId())) return;
        if(playerAnimationMap.get(player.getUniqueId()).equals(AnimationStatus.INSPECTING)) return;
        if(player.getPassengers().isEmpty()) return;

        stopEverything(player, gun);

        AnimationCommands.startInspecting(player, gun.getAnimationID());
        playerAnimationMap.put(player.getUniqueId(), AnimationStatus.INSPECTING);
    }

    public static void startReloadAnimation(Player player, Gun gun){

        if(!playerAnimationMap.containsKey(player.getUniqueId())) return;
        if(playerAnimationMap.get(player.getUniqueId()).equals(AnimationStatus.RELOADING)) return;
        if(player.getPassengers().isEmpty()) return;

        stopEverything(player, gun);

        AnimationCommands.startReloading(player, gun.getAnimationID());
        playerAnimationMap.put(player.getUniqueId(), AnimationStatus.RELOADING);
    }

    public static AnimationStatus getCurrentAnimationStatus(Player player){
        return playerAnimationMap.get(player.getUniqueId());
    }

    private static void stopEverything(Player player, Gun gun){
        AnimationCommands.stopIdle(player, gun.getAnimationID());
        AnimationCommands.stopShooting(player, gun.getAnimationID());
        AnimationCommands.stopInspecting(player, gun.getAnimationID());
        AnimationCommands.stopReloading(player, gun.getAnimationID());
    }



}

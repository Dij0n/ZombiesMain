package dijon.zombiesMain.Animation;

import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.entity.Display;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;
import org.bukkit.util.Transformation;

import java.util.HashMap;
import java.util.UUID;

public class AnimationManager {

    public static final HashMap<UUID, AnimationStatus> playerAnimationMap = new HashMap<>();

    public static void summonRig(Player player, Gun gun){

        if(playerAnimationMap.containsKey(player.getUniqueId())) return;

        AnimationCommands.summonRig(player, gun.getGunId());

        attachRigToPlayer(player, gun);

        playerAnimationMap.put(player.getUniqueId(), AnimationStatus.NONE);
        AnimationCommands.startUnHolster(player, gun.getGunId());

        long unHolsterTime = (long) (gun.getAnimationTimes().getUnholsterTime() * 20);

        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{

            //Checks to make sure you're still holding the gun
            if(PlayerDataManager.getCurrentlyEquipped(player) == null) return;
            if(!PlayerDataManager.getCurrentlyEquipped(player).getGunId().equals(gun.getGunId())) return;

            AnimationCommands.stopUnHolster(player, gun.getGunId());
            startIdleAnimation(player, gun);
        }, unHolsterTime);
    }

    public static void removeRig(Player player, Gun gun){
        if(!playerAnimationMap.containsKey(player.getUniqueId())) return;
        //if(player.getPassengers().isEmpty()) return;

        AnimationCommands.removeRig(player, gun.getGunId());
        playerAnimationMap.remove(player.getUniqueId());
    }

    public static void startIdleAnimation(Player player, Gun gun){

        if(!playerAnimationMap.containsKey(player.getUniqueId())) return;
        if(playerAnimationMap.get(player.getUniqueId()).equals(AnimationStatus.IDLE)) return;
        if(player.getPassengers().isEmpty()) return;

        stopCurrent(player, gun);

        if(player.isSneaking()){
            AnimationCommands.startScopeIdle(player, gun.getGunId());
        }else{
            AnimationCommands.startIdle(player, gun.getGunId());
        }

        playerAnimationMap.put(player.getUniqueId(), AnimationStatus.IDLE);
    }

    public static void startShootingAnimation(Player player, Gun gun){

        if(!playerAnimationMap.containsKey(player.getUniqueId())) return;
        if(player.getPassengers().isEmpty()) return;

        stopCurrent(player, gun);

        if(player.isSneaking()){
            AnimationCommands.startScopeShoot(player, gun.getGunId());
        }else{
            AnimationCommands.startShooting(player, gun.getGunId());
        }

        playerAnimationMap.put(player.getUniqueId(), AnimationStatus.SHOOTING);
    }

    public static void startReloadAnimation(Player player, Gun gun){

        if(!playerAnimationMap.containsKey(player.getUniqueId())) return;
        if(playerAnimationMap.get(player.getUniqueId()).equals(AnimationStatus.RELOADING)) return;
        if(player.getPassengers().isEmpty()) return;

        stopCurrent(player, gun);

        AnimationCommands.startReloading(player, gun.getGunId());
        playerAnimationMap.put(player.getUniqueId(), AnimationStatus.RELOADING);
    }

    public static void startInspectAnimation(Player player, Gun gun){

        if(!playerAnimationMap.containsKey(player.getUniqueId())) return;
        if(playerAnimationMap.get(player.getUniqueId()).equals(AnimationStatus.INSPECTING)) return;
        if(player.getPassengers().isEmpty()) return;

        stopCurrent(player, gun);

        AnimationCommands.startInspecting(player, gun.getGunId());
        playerAnimationMap.put(player.getUniqueId(), AnimationStatus.INSPECTING);
    }

    public static void startScoping(Player player, Gun gun){

        if(!playerAnimationMap.containsKey(player.getUniqueId())) return;
        if(playerAnimationMap.get(player.getUniqueId()).equals(AnimationStatus.RELOADING)) return;
        if(playerAnimationMap.get(player.getUniqueId()).equals(AnimationStatus.INSPECTING)) return;
        if(player.getPassengers().isEmpty()) return;

        stopEverything(player, gun);

        AnimationCommands.startScopeIn(player, gun.getGunId());

        long scopeInTime = (long) gun.getAnimationTimes().getScopeInTime() * 20;

        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{
            if(!player.isSneaking()) return;
            stopEverything(player, gun);

            if(playerAnimationMap.get(player.getUniqueId()).equals(AnimationStatus.SHOOTING)){
                AnimationCommands.startScopeShoot(player, gun.getGunId());
            }else{
                AnimationCommands.startScopeIdle(player, gun.getGunId());
            }

        }, scopeInTime);
    }

    public static void stopScoping(Player player, Gun gun){

        if(!playerAnimationMap.containsKey(player.getUniqueId())) return;
        if(playerAnimationMap.get(player.getUniqueId()).equals(AnimationStatus.RELOADING)) return;
        if(playerAnimationMap.get(player.getUniqueId()).equals(AnimationStatus.INSPECTING)) return;
        if(player.getPassengers().isEmpty()) return;

        stopEverything(player, gun);

        AnimationCommands.startScopeOut(player, gun.getGunId());

        long scopeOutTime = (long) gun.getAnimationTimes().getScopeOutTime() * 20;

        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{
            if(player.isSneaking()) return;
            stopEverything(player, gun);

            if(playerAnimationMap.get(player.getUniqueId()).equals(AnimationStatus.SHOOTING)){
                AnimationCommands.startShooting(player, gun.getGunId());
            }else{
                AnimationCommands.startIdle(player, gun.getGunId());
            }
        }, scopeOutTime);
    }

    public static AnimationStatus getCurrentAnimationStatus(Player player){
        return playerAnimationMap.getOrDefault(player.getUniqueId(), null);
    }

    private static void stopEverything(Player player, Gun gun){
        AnimationCommands.stopIdle(player, gun.getGunId());
        AnimationCommands.stopShooting(player, gun.getGunId());
        AnimationCommands.stopInspecting(player, gun.getGunId());
        AnimationCommands.stopReloading(player, gun.getGunId());
        AnimationCommands.stopScopeIn(player, gun.getGunId());
        AnimationCommands.stopScopeOut(player, gun.getGunId());
        AnimationCommands.stopScopeIdle(player, gun.getGunId());
        AnimationCommands.stopScopeShoot(player, gun.getGunId());
    }

    private static void stopCurrent(Player player, Gun gun){
        switch (playerAnimationMap.get(player.getUniqueId())){
            case IDLE -> {
                AnimationCommands.stopIdle(player, gun.getGunId());
                AnimationCommands.stopScopeIdle(player, gun.getGunId());
            }
            case SHOOTING -> {
                AnimationCommands.stopShooting(player, gun.getGunId());
                AnimationCommands.stopScopeShoot(player, gun.getGunId());
            }
            case INSPECTING -> {
                AnimationCommands.stopInspecting(player, gun.getGunId());
            }
            case RELOADING -> {
                AnimationCommands.stopReloading(player, gun.getGunId());
            }
        }
        AnimationCommands.stopScopeIn(player, gun.getGunId());
        AnimationCommands.stopScopeOut(player, gun.getGunId());
    }




    //Helpers

    public static void attachRigToPlayer(Player player, Gun gun){
        for(Entity e : player.getNearbyEntities(1, 1, 1)){
            if(e instanceof ItemDisplay itemDisplay && e.getScoreboardTags().contains("aj." + gun.getGunId() + ".root")){
                itemDisplay.addScoreboardTag(player.getUniqueId().toString());
                itemDisplay.setVisibleByDefault(false);
                player.showEntity(ZombiesMain.instance, itemDisplay);
                player.addPassenger(itemDisplay);
                billboard(itemDisplay);
            }
        }
    }

    public static void billboard(ItemDisplay root){
        for(Entity e : root.getPassengers()){
            if(e instanceof ItemDisplay itemDisplay){
                itemDisplay.setBillboard(Display.Billboard.CENTER);
            }
        }
    }



}

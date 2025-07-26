package dijon.zombiesMain.HUD;

import dijon.zombiesMain.Other.TextEffects;
import dijon.zombiesMain.Other.TextHelper;
import dijon.zombiesMain.ZombiesMain;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.title.Title;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.time.Duration;
import java.util.HashMap;
import java.util.UUID;

public class HitMarker extends BukkitRunnable {


    public static final HashMap<UUID, HitMarker> playerHitMarkerMap = new HashMap<>();

    Player player;
    int counter = 0;

    public HitMarker(Player player){
        this.player = player;
        runTaskTimer(ZombiesMain.instance, 0, 1);
    }


    @Override
    public void run() {
        player.showTitle(Title.title(
                Component.text(getMarkerChar(counter)).color(TextEffects.HITMARKERS), Component.empty(),
                Title.Times.times(Duration.ofMillis(0), Duration.ofMillis(100), Duration.ofMillis(100))));
        counter++;
        if(counter >= TextHelper.HITMARKERS.size()){
            playerHitMarkerMap.remove(player.getUniqueId());
            cancel();
        }
    }

    public String getMarkerChar(int count){
        return switch (count){
            case 0 -> TextHelper.HITMARKERS.getFirst();
            case 1 -> TextHelper.HITMARKERS.get(1);
            case 2 -> TextHelper.HITMARKERS.get(2);
            case 3 -> TextHelper.HITMARKERS.get(3);
            default -> TextHelper.HITMARKERS.get(4);
        };
    }

    public void reset(){
        counter = 0;
    }

    public static void newHitMarker(Player player){
        if(playerHitMarkerMap.containsKey(player.getUniqueId())){
            playerHitMarkerMap.get(player.getUniqueId()).reset();
            return;
        }
        HitMarker hitMarker = new HitMarker(player);
        playerHitMarkerMap.put(player.getUniqueId(), hitMarker);
    }
}

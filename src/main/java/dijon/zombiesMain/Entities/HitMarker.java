package dijon.zombiesMain.Entities;

import dijon.zombiesMain.ZombiesMain;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.title.Title;
import net.kyori.adventure.title.TitlePart;
import org.bukkit.Color;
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
                Component.text(getMarkerChar(counter)).color(TextColor.color(0x4e5c24)), Component.empty(),
                Title.Times.times(Duration.ofMillis(0), Duration.ofMillis(100), Duration.ofMillis(100))));
        counter++;
        if(counter >= 5){
            playerHitMarkerMap.remove(player.getUniqueId());
            cancel();
        }
    }

    public String getMarkerChar(int count){
        return switch (count){
            case 0 -> "\uE01A";
            case 1 -> "\uE01B";
            case 2 -> "\uE01C";
            case 3 -> "\uE01D";
            default -> "\uE01E";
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

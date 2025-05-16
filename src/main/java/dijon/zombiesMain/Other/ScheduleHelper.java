package dijon.zombiesMain.Other;

import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;

public class ScheduleHelper {


    public static void runLater(Runnable runnable, int ticks){
        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, runnable, ticks);
    }

    public static void runLater(Runnable runnable, long ticks){
        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, runnable, ticks);
    }
}

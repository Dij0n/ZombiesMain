package dijon.zombiesMain.HUD;

import dijon.zombiesMain.Data.GlobalManager;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class HUDDisplay extends BukkitRunnable {

    ZombiesMain plugin;
    GlobalManager globalManager;

    public HUDDisplay(ZombiesMain plugin, GlobalManager globalManager){
        this.plugin = plugin;
        this.globalManager = globalManager;
    }

    @Override
    public void run() {
        for(Player p : Bukkit.getOnlinePlayers()){

            if(globalManager.getPlayerDataManager().getCurrentlyEquipped(p) == null) return;

            Gun gun = globalManager.getPlayerDataManager().getCurrentlyEquipped(p);
            int ammo = gun.getClipAmmo();
            int reserveAmmo = gun.getReserveAmmo();
            int points = globalManager.getPlayerDataManager().getPoints(p);

            String space = NumberCodes.SPACE.toString();
            String ammoString = getBigStringOfNum(ammo);
            String reserveString = getSmallStringOfNum(reserveAmmo);

            p.sendActionBar(space + ammoString + " " + reserveString);
        }
    }

    public String intToBigText(int num){
        NumberCodes text = switch (num) {
            case 1 -> NumberCodes.ONE;
            case 2 -> NumberCodes.TWO;
            case 3 -> NumberCodes.THREE;
            case 4 -> NumberCodes.FOUR;
            case 5 -> NumberCodes.FIVE;
            case 6 -> NumberCodes.SIX;
            case 7 -> NumberCodes.SEVEN;
            case 8 -> NumberCodes.EIGHT;
            case 9 -> NumberCodes.NINE;
            default -> NumberCodes.ZERO;
        };
        return text.toString();
    }

    public String intToSmallText(int num){
        NumberCodes text = switch (num) {
            case 1 -> NumberCodes.ONES;
            case 2 -> NumberCodes.TWOS;
            case 3 -> NumberCodes.THREES;
            case 4 -> NumberCodes.FOURS;
            case 5 -> NumberCodes.FIVES;
            case 6 -> NumberCodes.SIXS;
            case 7 -> NumberCodes.SEVENS;
            case 8 -> NumberCodes.EIGHTS;
            case 9 -> NumberCodes.NINES;
            default -> NumberCodes.ZEROS;
        };
        return text.toString();
    }

    public String getBigStringOfNum(int number){
        //MEMOIZATION SO THAT NUMBER ISN'T CALCULATED INFINITELY
        if(number < 10){
            return intToBigText(number);
        }
        if(number < 100){
            String string = "";

            string += intToBigText((int) Math.floor((double) number / 10));
            string += intToBigText(number % 10);
            return string;
        }
        if(number < 1000){
            String string = "";
            string += intToBigText((int) Math.floor((double) number / 100));
            string += intToBigText((int) Math.floor((double) (number % 100) / 10));
            string += intToBigText(number % 10);
            return string;
        }
        return "";
    }

    public String getSmallStringOfNum(int number){
        //MEMOIZATION SO THAT NUMBER ISN'T CALCULATED INFINITELY
        if(number < 10){
            return intToSmallText(number);
        }
        if(number < 100){
            String string = "";

            string += intToSmallText((int) Math.floor((double) number / 10));
            string += intToSmallText(number % 10);
            return string;
        }
        if(number < 1000){
            String string = "";
            string += intToSmallText((int) Math.floor((double) number / 100));
            string += intToSmallText((int) Math.floor((double) (number % 100) / 10));
            string += intToSmallText(number % 10);
            return string;
        }
        return "";
    }
}

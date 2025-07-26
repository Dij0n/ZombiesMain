package dijon.zombiesMain.Other;

import dijon.zombiesMain.Data.Perks.Enums.Perk;

import java.util.List;

public class TextHelper {

    public static final String SPACE = "                                                                                                                              ";
    public static final String ONE = "\uE000";
    public static final String TWO = "\uE001";
    public static final String THREE = "\uE002";
    public static final String FOUR = "\uE003";
    public static final String FIVE = "\uE004";
    public static final String SIX = "\uE005";
    public static final String SEVEN = "\uE006";
    public static final String EIGHT = "\uE007";
    public static final String NINE = "\uE008";
    public static final String ZERO = "\uE009";
    public static final String ONES = "\uE00A";
    public static final String TWOS = "\uE00B";
    public static final String THREES = "\uE00C";
    public static final String FOURS = "\uE00D";
    public static final String FIVES = "\uE00E";
    public static final String SIXS = "\uE00F";
    public static final String SEVENS = "\uE010";
    public static final String EIGHTS = "\uE011";
    public static final String NINES= "\uE012";
    public static final String ZEROS = "\uE013";

    public static final String JUG = "\uE020";
    public static final String DOUBLE = "\uE021";
    public static final String SPEED = "\uE022";
    public static final String MULE = "\uE023";
    public static final String QUICK = "\uE024";
    public static final String WIDOW = "\uE025";
    public static final String TOMBSTONE = "\uE026";
    public static final String VULTURE = "\uE027";
    public static final String DEATH = "\uE028";
    public static final String MELEE = "\uE029";
    public static final String DEADSHOT = "\uE02A";
    public static final String STAMINA = "\uE02B";
    public static final String WHO = "\uE02C";
    public static final String ELECTRIC = "\uE02D";
    public static final String PHD = "\uE02E";
    public static final String ELEMENTAL = "\uE02F";

    public static final List<String> HITMARKERS = List.of("\uE030", "\uE031", "\uE032", "\uE033", "\uE034");

    //NUMBERS
    private static String intToBigText(int num){
        return switch (num) {
            case 1 -> TextHelper.ONE;
            case 2 -> TextHelper.TWO;
            case 3 -> TextHelper.THREE;
            case 4 -> TextHelper.FOUR;
            case 5 -> TextHelper.FIVE;
            case 6 -> TextHelper.SIX;
            case 7 -> TextHelper.SEVEN;
            case 8 -> TextHelper.EIGHT;
            case 9 -> TextHelper.NINE;
            default -> TextHelper.ZERO;
        };
    }
    private static String intToSmallText(int num){
        return switch (num) {
            case 1 -> TextHelper.ONES;
            case 2 -> TextHelper.TWOS;
            case 3 -> TextHelper.THREES;
            case 4 -> TextHelper.FOURS;
            case 5 -> TextHelper.FIVES;
            case 6 -> TextHelper.SIXS;
            case 7 -> TextHelper.SEVENS;
            case 8 -> TextHelper.EIGHTS;
            case 9 -> TextHelper.NINES;
            default -> TextHelper.ZEROS;
        };
    }
    public static String getBigStringOfNum(int number){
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
    public static String getSmallStringOfNum(int number){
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

    //PERKS
    private static String perkToText(Perk perk){
        return switch (perk){
            case Perk.JUG -> JUG;
            case Perk.DOUBLE -> DOUBLE;
            case Perk.SPEED -> SPEED;
            case Perk.QUICK -> QUICK;
            case Perk.MULE -> MULE;
            case Perk.DEADSHOT -> DEADSHOT;
            case Perk.DEATH -> DEATH;
            case Perk.ELECTRIC -> ELECTRIC;
            case Perk.ELEMENTAL -> ELEMENTAL;
            case Perk.MELEE -> MELEE;
            case Perk.PHD -> PHD;
            case Perk.STAMINA -> STAMINA;
            case Perk.TOMBSTONE -> TOMBSTONE;
            case Perk.VULTURE -> VULTURE;
            case Perk.WHO -> WHO;
            case Perk.WIDOW -> WIDOW;
        };
    }
    public static String getPerkList(List<Perk> perkList){
        StringBuilder perks = new StringBuilder();
        for(Perk perk : perkList){
            perks.append(perkToText(perk));
        }
        return perks.toString();
    }

}

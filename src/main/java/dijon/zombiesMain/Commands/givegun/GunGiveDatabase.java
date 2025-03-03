package dijon.zombiesMain.Commands.givegun;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class GunGiveDatabase {

    public static HashMap<String, Set<String>> gunAndSkinList = new HashMap<>();

    public static void initialize(){
        gunAndSkinList.put("ak19", new HashSet<>());
        gunAndSkinList.put("olympia", new HashSet<>());
        gunAndSkinList.put("revolver", new HashSet<>());
        gunAndSkinList.put("raygun", new HashSet<>());
        gunAndSkinList.put("m14", new HashSet<>());

        HashSet<String> coltStrings = new HashSet<>();
        coltStrings.add("red");
        coltStrings.add("orange");
        coltStrings.add("yellow");
        coltStrings.add("green");
        coltStrings.add("blue");
        coltStrings.add("purple");
        coltStrings.add("pink");

        gunAndSkinList.put("colt", coltStrings);
    }


}

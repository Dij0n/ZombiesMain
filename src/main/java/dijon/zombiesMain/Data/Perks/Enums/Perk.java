package dijon.zombiesMain.Data.Perks.Enums;

import dijon.zombiesMain.Data.Perks.PerkBehavior.*;
import dijon.zombiesMain.Data.Perks.Templates.PerkBehavior;

import java.util.HashSet;
import java.util.Set;

public enum Perk {

    JUG(new Juggernog()),
    DOUBLE(new DoubleTap()),
    SPEED(new SpeedCola()),
    MULE(new MuleKick()),
    QUICK(new QuickRevive()),
    DEADSHOT(new DeadshotDaq()),
    DEATH(new DeathPerception()),
    ELECTRIC(new ElectricCherry()),
    ELEMENTAL(new ElementalPop()),
    MELEE(new MeleeMach()),
    PHD(new PhdFlopper()),
    STAMINA(new StaminUp()),
    TOMBSTONE(new TombstoneSoda()),
    VULTURE(new VultureAid()),
    WHO(new WhosWho()),
    WIDOW(new WidowsWine());

    final PerkBehavior perkBehavior;

    Perk(PerkBehavior perkBehavior){
        this.perkBehavior = perkBehavior;
    }

    public PerkBehavior getPerk(){
        return perkBehavior;
    }

    //Global Methods

    public static final Set<Perk> globalPerkList = new HashSet<>();

    public static void initializePerkList(){
        globalPerkList.add(JUG);
        globalPerkList.add(DOUBLE);
        globalPerkList.add(SPEED);
        globalPerkList.add(QUICK);
        globalPerkList.add(MULE);
        globalPerkList.add(DEADSHOT);
        globalPerkList.add(DEATH);
        globalPerkList.add(ELECTRIC);
        globalPerkList.add(ELEMENTAL);
        globalPerkList.add(MELEE);
        globalPerkList.add(PHD);
        globalPerkList.add(STAMINA);
        globalPerkList.add(TOMBSTONE);
        globalPerkList.add(VULTURE);
        globalPerkList.add(WHO);
        globalPerkList.add(WIDOW);
    }

    public static Set<Perk> getGlobalPerkList(){
        return globalPerkList;
    }




}

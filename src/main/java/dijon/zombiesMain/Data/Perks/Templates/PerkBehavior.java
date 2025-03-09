package dijon.zombiesMain.Data.Perks.Templates;

public abstract class PerkBehavior {

    String name;

    public PerkBehavior(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

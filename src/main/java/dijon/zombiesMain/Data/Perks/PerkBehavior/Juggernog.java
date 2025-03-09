package dijon.zombiesMain.Data.Perks.PerkBehavior;

import dijon.zombiesMain.Data.Perks.Templates.OnEquip;
import dijon.zombiesMain.Data.Perks.Templates.PerkBehavior;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Player;

public class Juggernog extends PerkBehavior implements OnEquip {

    public Juggernog() {
        super("juggernog");
    }

    @Override
    public void onEquip(Player player) {
        player.getAttribute(Attribute.MAX_HEALTH).setBaseValue(40);
        player.setHealth(40);
    }

    @Override
    public void onDequip(Player player) {
        player.setHealth(20);
        player.getAttribute(Attribute.MAX_HEALTH).setBaseValue(20);
    }
}

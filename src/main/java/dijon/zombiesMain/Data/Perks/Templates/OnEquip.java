package dijon.zombiesMain.Data.Perks.Templates;

import org.bukkit.entity.Player;

public interface OnEquip {

    void onEquip(Player player);
    void onDequip(Player player);

}

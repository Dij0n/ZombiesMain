package dijon.zombiesMain.Items.Guns;

import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Items.CustomItems.Interfaces.Recolor;
import dijon.zombiesMain.Items.Guns.BaseGuns.GunHeldItemAnimator;
import org.bukkit.entity.Player;

public class BlueColt extends Colt implements Recolor{

    public BlueColt(){
        this.gunId = "colt_blue";
    }

    @Override
    public String getRecolorID() {
        return "blue";
    }

    @Override
    public String getParentID() {
        return "colt";
    }
}

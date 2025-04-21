package dijon.zombiesMain.HUD;

import dijon.zombiesMain.Data.Perks.Enums.Perk;
import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;

public class HUDDisplay extends BukkitRunnable {

    static final int AMMO_COLOR = 0xfafa00;

    @Override
    public void run() {
        for(Player p : Bukkit.getOnlinePlayers()){
            showActionBar(p);
        }
    }

    private void showActionBar(Player p){
        String space = "";
        String ammoString = "";
        String reserveString = "";

        if(PlayerDataManager.getCurrentlyEquippedGun(p) != null){
            Gun gun = PlayerDataManager.getCurrentlyEquippedGun(p);
            int ammo = gun.getClipAmmo();
            int reserveAmmo = gun.getReserveAmmo();
            int points = PlayerDataManager.getPoints(p);
            space = TextHelper.SPACE;
            ammoString = TextHelper.getBigStringOfNum(ammo);
            reserveString = TextHelper.getSmallStringOfNum(reserveAmmo);
        }

        List<Perk> perkList = PlayerDataManager.getPerks(p);

        String perkListString = TextHelper.getPerkList(perkList);

        Component ammoText = Component.text(space + ammoString + " " + reserveString).color(TextColor.color(AMMO_COLOR));

        p.sendActionBar(ammoText);
        //p.sendActionBar(perkListString);
    }

    //HELPERS

}

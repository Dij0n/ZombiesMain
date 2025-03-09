package dijon.zombiesMain.HUD;

import dijon.zombiesMain.Data.Perks.Enums.Perk;
import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.ZombiesMain;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.security.KeyStore;
import java.util.HashMap;
import java.util.List;
import java.util.PrimitiveIterator;
import java.util.UUID;

public class HUDDisplay extends BukkitRunnable {

    public static final HashMap<UUID, BossBar> bossBarMap = new HashMap<>();

    @Override
    public void run() {
        for(Player p : Bukkit.getOnlinePlayers()){
            showActionBar(p);
            showBossBar(p);
        }
    }

    private void showActionBar(Player p){
        String space = "";
        String ammoString = "";
        String reserveString = "";

        if(PlayerDataManager.getCurrentlyEquipped(p) != null){
            Gun gun = PlayerDataManager.getCurrentlyEquipped(p);
            int ammo = gun.getClipAmmo();
            int reserveAmmo = gun.getReserveAmmo();
            int points = PlayerDataManager.getPoints(p);
            space = TextHelper.SPACE;
            ammoString = TextHelper.getBigStringOfNum(ammo);
            reserveString = TextHelper.getSmallStringOfNum(reserveAmmo);
        }

        List<Perk> perkList = PlayerDataManager.getPerks(p);

        String perkListString = TextHelper.getPerkList(perkList);

        //p.sendActionBar(space + ammoString + " " + reserveString);
        p.sendActionBar(perkListString);
    }

    private void showBossBar(Player p){
        reloadBossBars(p);
        BossBar bossBar = bossBarMap.get(p.getUniqueId());
        bossBar.name(Component.text(TextHelper.getPerkList(PlayerDataManager.getPerks(p))));
    }

    private void reloadBossBars(Player p){
        if(!bossBarMap.containsKey(p.getUniqueId())){
            BossBar bossBar = BossBar.bossBar(Component.text(""), 0, BossBar.Color.WHITE, BossBar.Overlay.PROGRESS);
            bossBar.addViewer(p);
            bossBarMap.put(p.getUniqueId(), bossBar);
        }
    }

    //HELPERS

    public static void playerLeave(Player p){
        if(!bossBarMap.containsKey(p.getUniqueId())) return;
        bossBarMap.get(p.getUniqueId()).removeViewer(p);
        bossBarMap.remove(p.getUniqueId());
    }

}

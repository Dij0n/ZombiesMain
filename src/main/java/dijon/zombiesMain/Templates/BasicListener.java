package dijon.zombiesMain.Templates;

import dijon.zombiesMain.Data.GameManager;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.event.Listener;

import java.util.Random;

public abstract class BasicListener implements Listener {

    protected final ZombiesMain plugin;
    protected final GameManager gameManager;

    public BasicListener(ZombiesMain plugin, GameManager gameManager) {
        this.plugin = plugin;
        this.gameManager = gameManager;
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }


}

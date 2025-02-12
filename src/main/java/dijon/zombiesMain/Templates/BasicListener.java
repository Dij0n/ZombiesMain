package dijon.zombiesMain.Templates;

import dijon.zombiesMain.Data.GlobalManager;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.event.Listener;

public abstract class BasicListener implements Listener {

    protected final ZombiesMain plugin;
    protected final GlobalManager globalManager;

    public BasicListener(ZombiesMain plugin, GlobalManager globalManager) {
        this.plugin = plugin;
        this.globalManager = globalManager;
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }


}

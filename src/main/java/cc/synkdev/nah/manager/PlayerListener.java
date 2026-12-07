package cc.synkdev.nah.manager;

import cc.synkdev.nah.NexusAuctionHouse;
import cc.synkdev.nexuscore.bukkit.manager.Lang;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class PlayerListener implements Listener {
    private final NexusAuctionHouse core = NexusAuctionHouse.getInstance();
    @EventHandler
    public void onJoin (PlayerJoinEvent event) {
        Player p = event.getPlayer();
        if (core.retrieveMap.containsKey(p.getUniqueId()) && !core.retrieveMap.get(p.getUniqueId()).isEmpty()) {
            p.sendMessage(core.prefix()+ ChatColor.GOLD+ Lang.translate("notifyExpîred", core));
        }
    }
}

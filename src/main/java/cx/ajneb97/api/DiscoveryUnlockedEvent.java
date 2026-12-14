package cx.ajneb97.api;

import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerEvent;

/** Emitted after Codex grants a discovery for the first time. */
public final class DiscoveryUnlockedEvent extends PlayerEvent {
    private static final HandlerList HANDLERS = new HandlerList();

    private final String categoryId;
    private final String discoveryId;

    public DiscoveryUnlockedEvent(Player player, String categoryId, String discoveryId) {
        super(player);
        this.categoryId = categoryId;
        this.discoveryId = discoveryId;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public String getDiscoveryId() {
        return discoveryId;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}

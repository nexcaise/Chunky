package org.popcraft.chunky.platform;

import org.popcraft.chunky.ChunkyNukkitX;
import org.popcraft.chunky.integration.Integration;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class NukkitXServer implements Server {
    // Bedrock Edition world limit (matches the value used by other platforms)
    private static final int MAX_WORLD_SIZE = 29999984;
    private final ChunkyNukkitX plugin;
    private final Map<String, Integration> integrations;

    public NukkitXServer(final ChunkyNukkitX plugin) {
        this.plugin = plugin;
        this.integrations = new HashMap<>();
    }

    @Override
    public Map<String, Integration> getIntegrations() {
        return integrations;
    }

    @Override
    public Optional<World> getWorld(final String name) {
        return Optional.ofNullable(plugin.getServer().getLevelByName(name)).map(NukkitXWorld::new);
    }

    @Override
    public List<World> getWorlds() {
        final List<World> worlds = new ArrayList<>();
        plugin.getServer().getLevels().values().forEach(level -> worlds.add(new NukkitXWorld(level)));
        return worlds;
    }

    @Override
    public int getMaxWorldSize() {
        return MAX_WORLD_SIZE;
    }

    /**
     * PowerNukkitX does not expose a Java-style level data version, and Bedrock worlds are stored in
     * LevelDB rather than Anvil region files, so this value is only used for the (unsupported) Anvil
     * region-status optimisation. Returning 0 disables that path safely.
     */
    @Override
    public int getDataVersion() {
        return 0;
    }

    @Override
    public Sender getConsole() {
        return new NukkitXSender(plugin.getServer().getConsoleSender());
    }

    @Override
    public Collection<Player> getPlayers() {
        final Collection<Player> players = new ArrayList<>();
        plugin.getServer().getOnlinePlayers().values().forEach(player -> players.add(new NukkitXPlayer(player)));
        return players;
    }

    @Override
    public Optional<Player> getPlayer(final String name) {
        return Optional.ofNullable(plugin.getServer().getPlayer(name)).map(NukkitXPlayer::new);
    }

    @Override
    public Config getConfig() {
        return plugin.getChunky().getConfig();
    }
}

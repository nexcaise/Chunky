package org.popcraft.chunky.platform;

import org.popcraft.chunky.platform.util.Location;
import org.powernukkitx.level.Level;
import org.powernukkitx.level.Position;
import org.powernukkitx.math.Vector3;

import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public class NukkitXWorld implements World {
    // Bedrock Edition default sea level
    private static final int SEA_LEVEL = 62;
    private final Level level;
    private final Border worldBorder;

    public NukkitXWorld(final Level level) {
        this.level = level;
        this.worldBorder = new NukkitXBorder(level);
    }

    @Override
    public String getName() {
        return level.getName();
    }

    @Override
    public String getKey() {
        return level.getName();
    }

    @Override
    public CompletableFuture<Boolean> isChunkGenerated(final int x, final int z) {
        // Load off the chunk IO executor (never generating) and report whether terrain generation finished.
        return level.getChunkAsync(x, z, false).thenApply(chunk -> chunk != null && chunk.isGenerated());
    }

    @Override
    public CompletableFuture<Void> getChunkAtAsync(final int x, final int z) {
        return level.getChunkAsync(x, z, true).thenRun(() -> { });
    }

    @Override
    public UUID getUUID() {
        return UUID.nameUUIDFromBytes(level.getName().getBytes(StandardCharsets.UTF_8));
    }

    @Override
    public int getSeaLevel() {
        return SEA_LEVEL;
    }

    @Override
    public Location getSpawn() {
        final Position spawn = level.getSpawnLocation();
        return new Location(this, spawn.getX(), spawn.getY(), spawn.getZ());
    }

    @Override
    public Border getWorldBorder() {
        return worldBorder;
    }

    @Override
    public int getElevation(final int x, final int z) {
        return level.getHighestBlockAt(x, z) + 1;
    }

    @Override
    public int getMaxElevation() {
        return level.getDimensionData().getMaxHeight();
    }

    @Override
    public void playEffect(final Player player, final String effect) {
        // Bukkit-style effect names do not map onto Bedrock Edition particles, so this is a no-op.
    }

    @Override
    public void playSound(final Player player, final String sound) {
        final Location location = player.getLocation();
        level.addSound(new Vector3(location.getX(), location.getY(), location.getZ()), sound, 2f, 1f, ((NukkitXPlayer) player).getPlayer());
    }

    /**
     * Bedrock worlds are stored in LevelDB and have no Anvil region/entity/poi directories, so the
     * trim and region-status features are not available on this platform.
     */
    @Override
    public Optional<Path> getDirectory(final String name) {
        return Optional.empty();
    }

    public Level getLevel() {
        return level;
    }
}

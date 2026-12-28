package org.popcraft.chunky.platform;

import org.popcraft.chunky.platform.util.Vector2;
import org.popcraft.chunky.shape.ShapeType;
import org.powernukkitx.level.Level;
import org.powernukkitx.level.Position;

public class NukkitXBorder implements Border {
    // Bedrock Edition world limit (matches the value used by other platforms)
    private static final double MAX_WORLD_SIZE = 29999984d;
    private final Level level;

    public NukkitXBorder(final Level level) {
        this.level = level;
    }

    @Override
    public Vector2 getCenter() {
        // PowerNukkitX has no Java-style world border, so the spawn point is used as the center.
        final Position spawn = level.getSpawnLocation();
        return Vector2.of(spawn.getX(), spawn.getZ());
    }

    @Override
    public double getRadiusX() {
        return MAX_WORLD_SIZE / 2d;
    }

    @Override
    public double getRadiusZ() {
        return MAX_WORLD_SIZE / 2d;
    }

    @Override
    public String getShape() {
        return ShapeType.SQUARE;
    }
}

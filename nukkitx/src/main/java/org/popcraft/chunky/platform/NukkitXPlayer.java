package org.popcraft.chunky.platform;

import org.popcraft.chunky.platform.util.Location;

import java.util.UUID;

import static org.popcraft.chunky.util.Translator.translateKey;

public class NukkitXPlayer extends NukkitXSender implements Player {
    private final org.powernukkitx.Player player;

    public NukkitXPlayer(final org.powernukkitx.Player player) {
        super(player);
        this.player = player;
    }

    public org.powernukkitx.Player getPlayer() {
        return player;
    }

    @Override
    public boolean isPlayer() {
        return true;
    }

    @Override
    public String getName() {
        return player.getName();
    }

    @Override
    public World getWorld() {
        return new NukkitXWorld(player.getLevel());
    }

    @Override
    public Location getLocation() {
        final org.powernukkitx.level.Location location = player.getLocation();
        return new Location(getWorld(), location.getX(), location.getY(), location.getZ(), (float) location.getYaw(), (float) location.getPitch());
    }

    @Override
    public UUID getUUID() {
        return player.getUniqueId();
    }

    @Override
    public void teleport(final Location location) {
        final org.powernukkitx.level.Location nukkitLocation = new org.powernukkitx.level.Location(location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch(), ((NukkitXWorld) location.getWorld()).getLevel());
        player.teleport(nukkitLocation);
    }

    @Override
    public void sendActionBar(final String key) {
        player.sendTip(formatColored(translateKey(key, false)));
    }
}

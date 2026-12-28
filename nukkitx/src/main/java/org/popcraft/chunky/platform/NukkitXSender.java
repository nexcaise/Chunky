package org.popcraft.chunky.platform;

import org.popcraft.chunky.platform.util.Location;
import org.powernukkitx.command.CommandSender;
import org.powernukkitx.level.Level;

import static org.popcraft.chunky.util.Translator.translateKey;

public class NukkitXSender implements Sender {
    private final CommandSender sender;

    public NukkitXSender(final CommandSender sender) {
        this.sender = sender;
    }

    @Override
    public boolean isPlayer() {
        return sender.isPlayer();
    }

    @Override
    public String getName() {
        return sender.getName();
    }

    @Override
    public World getWorld() {
        final Level level = sender.getServer().getDefaultLevel();
        return new NukkitXWorld(level);
    }

    @Override
    public Location getLocation() {
        return new Location(getWorld(), 0, 0, 0, 0, 0);
    }

    @Override
    public boolean hasPermission(final String permission) {
        return sender.hasPermission(permission);
    }

    @Override
    public void sendMessage(final String key, final boolean prefixed, final Object... args) {
        sender.sendMessage(formatColored(translateKey(key, prefixed, args)));
    }

    /**
     * Converts legacy {@code &} colour codes into the {@code §} codes understood by Bedrock Edition.
     */
    protected String formatColored(final String message) {
        return message.replace('&', '§');
    }
}

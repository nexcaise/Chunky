package org.popcraft.chunky.platform;

import org.popcraft.chunky.ChunkyNukkitX;
import org.popcraft.chunky.util.Input;
import org.popcraft.chunky.util.Translator;

import java.nio.file.Path;

public class NukkitXConfig implements Config {
    private final ChunkyNukkitX plugin;

    public NukkitXConfig(final ChunkyNukkitX plugin) {
        this.plugin = plugin;
        plugin.saveDefaultConfig();
        Translator.setLanguage(getLanguage());
    }

    @Override
    public Path getDirectory() {
        return plugin.getDataFolder().toPath();
    }

    @Override
    public int getVersion() {
        return plugin.getConfig().getInt("version", 0);
    }

    @Override
    public String getLanguage() {
        return Input.checkLanguage(plugin.getConfig().getString("language", "en"));
    }

    @Override
    public boolean getContinueOnRestart() {
        return plugin.getConfig().getBoolean("continue-on-restart", false);
    }

    @Override
    public boolean isForceLoadExistingChunks() {
        return plugin.getConfig().getBoolean("force-load-existing-chunks", false);
    }

    @Override
    public boolean isSilent() {
        return plugin.getConfig().getBoolean("silent", false);
    }

    @Override
    public void setSilent(final boolean silent) {
        plugin.getConfig().set("silent", silent);
        plugin.saveConfig();
    }

    @Override
    public int getUpdateInterval() {
        return plugin.getConfig().getInt("update-interval", 1);
    }

    @Override
    public void setUpdateInterval(final int updateInterval) {
        plugin.getConfig().set("update-interval", updateInterval);
        plugin.saveConfig();
    }

    @Override
    public int getPlayerPauseCount() {
        return plugin.getConfig().getInt("player-pause-count", 0);
    }

    @Override
    public void reload() {
        plugin.reloadConfig();
    }
}

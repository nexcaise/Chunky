package org.popcraft.chunky;

import org.popcraft.chunky.api.ChunkyAPI;
import org.popcraft.chunky.command.ChunkyCommand;
import org.popcraft.chunky.command.CommandArguments;
import org.popcraft.chunky.command.CommandLiteral;
import org.popcraft.chunky.platform.NukkitXConfig;
import org.popcraft.chunky.platform.NukkitXPlayer;
import org.popcraft.chunky.platform.NukkitXSender;
import org.popcraft.chunky.platform.NukkitXServer;
import org.popcraft.chunky.platform.Sender;
import org.popcraft.chunky.util.TranslationKey;
import org.powernukkitx.Player;
import org.powernukkitx.command.Command;
import org.powernukkitx.command.CommandSender;
import org.powernukkitx.plugin.PluginBase;
import org.powernukkitx.plugin.service.ServicePriority;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class ChunkyNukkitX extends PluginBase {
    private static final String COMMAND_PERMISSION_KEY = "chunky.command.";
    private Chunky chunky;

    @Override
    public void onEnable() {
        this.chunky = new Chunky(new NukkitXServer(this), new NukkitXConfig(this));
        getServer().getServiceManager().register(Chunky.class, chunky, this, ServicePriority.NORMAL);
        getServer().getServiceManager().register(ChunkyAPI.class, chunky.getApi(), this, ServicePriority.NORMAL);
        if (chunky.getConfig().getContinueOnRestart()) {
            final Runnable continueTask = () -> chunky.getCommands().get(CommandLiteral.CONTINUE).execute(chunky.getServer().getConsole(), CommandArguments.empty());
            getServer().getScheduler().scheduleTask(this, continueTask);
        }
    }

    @Override
    public void onDisable() {
        if (chunky != null) {
            chunky.disable();
        }
    }

    @Override
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        final Sender nukkitSender = sender instanceof final Player player ? new NukkitXPlayer(player) : new NukkitXSender(sender);
        final Map<String, ChunkyCommand> commands = chunky.getCommands();
        final CommandArguments arguments = CommandArguments.of(Arrays.copyOfRange(args, Math.min(1, args.length), args.length));
        if (args.length > 0 && commands.containsKey(args[0].toLowerCase(Locale.ROOT))) {
            if (sender.hasPermission(COMMAND_PERMISSION_KEY + args[0].toLowerCase(Locale.ROOT))) {
                commands.get(args[0].toLowerCase(Locale.ROOT)).execute(nukkitSender, arguments);
            } else {
                nukkitSender.sendMessage(TranslationKey.COMMAND_NO_PERMISSION);
            }
        } else {
            commands.get(CommandLiteral.HELP).execute(nukkitSender, arguments);
        }
        return true;
    }

    public Chunky getChunky() {
        return chunky;
    }
}

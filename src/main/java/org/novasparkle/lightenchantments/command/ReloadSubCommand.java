package org.novasparkle.lightenchantments.command;

import org.bukkit.command.CommandSender;
import org.novasparkle.lightenchantments.configuration.ConfigManager;
import org.novasparkle.lunaspring.API.commands.Invocation;
import org.novasparkle.lunaspring.API.commands.LunaCompleter;
import org.novasparkle.lunaspring.API.commands.annotations.Check;
import org.novasparkle.lunaspring.API.commands.annotations.SubCommand;

import java.util.List;

@SubCommand(appliedCommand = "le", commandIdentifiers = {"reload", "rl"})
@Check(permissions = "le.reload", flags = {})
public class ReloadSubCommand implements Invocation {

    @Override
    public void invoke(CommandSender sender, String[] strings) {
        ConfigManager.reload();
        ConfigManager.sendMessage(sender, "reload");
    }
}

package com.earth2me.essentials.selectors.interceptors;

import com.earth2me.essentials.selectors.services.SelectorResolver;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

import java.util.List;
import java.util.logging.Logger;

public class CommandInterceptor implements CommandExecutor {
    private final SelectorResolver resolver = new SelectorResolver();
    private final CommandExecutor originalExecutor;
    //private final Logger logger = Logger.getLogger("EssentialsJoebobUtils");

    public CommandInterceptor(CommandExecutor originalExecutor) {
        this.originalExecutor = originalExecutor;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        // 1. Find selector
        int argIndex = -1;
        for (int i = 0; i < args.length; i++) {
        	//logger.info("Command arg found: " + args[i]);
            if (args[i].startsWith("@")) {
                argIndex = i;
                break;
            }
        }

        // 2. If NO selector, just call the original executor immediately
        if (argIndex == -1) {
        	//logger.info("Command does not contain an '@'...");
            originalExecutor.onCommand(sender, command, label, args);
            return true;
        }

        // 3. If selector FOUND, resolve and execute
       // logger.info("Resolving targets...");
        List<String> targets = resolver.resolveTargetNames(sender, args[argIndex]);
        if (targets.isEmpty()) {
            sender.sendMessage("§cNo targets found.");
            return true;
        }

        for (String targetName : targets) {
            String[] newArgs = args.clone();
            newArgs[argIndex] = targetName;
            originalExecutor.onCommand(sender, command, label, newArgs);
        }
        return true;
    }
}
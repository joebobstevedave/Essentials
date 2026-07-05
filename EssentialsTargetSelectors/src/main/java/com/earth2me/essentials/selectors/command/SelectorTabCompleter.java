package com.earth2me.essentials.selectors.command;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SelectorTabCompleter implements TabCompleter {

    private final List<String> selectors = new ArrayList<>();
    final Logger logger =  Logger.getLogger("EssentialsJobobUtils");

    public SelectorTabCompleter() {
        selectors.add("@a");
        selectors.add("@r");
        selectors.add("@p");
        selectors.add("@s");
        selectors.add("@a[");
        selectors.add("@r[");
        selectors.add("@p[");
        selectors.add("@s[");
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> completions = new ArrayList<>();
        logger.log(Level.INFO, "On tab complete check...");
        
        // Only provide selectors if the user has permission
        if (!sender.hasPermission("essxselectors.use")) {
            return completions;
        }

        // Logic: Only suggest selectors if the last argument is empty or starts with @
        String lastArg = args[args.length - 1];
        if (lastArg.startsWith("@")) {
            for (String selector : selectors) {
                if (selector.startsWith(lastArg)) {
                    completions.add(selector);
                }
            }
        } else if (lastArg.isEmpty()) {
            completions.addAll(selectors);
        }

        return completions;
    }
}
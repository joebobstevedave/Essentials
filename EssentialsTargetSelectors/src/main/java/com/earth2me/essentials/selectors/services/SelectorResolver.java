package com.earth2me.essentials.selectors.services;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class SelectorResolver {
	//private final Logger logger = Logger.getLogger("EssentialsJoebobUtils");

    /**
     * Resolves a selector (like @a, @p, etc) into a list of Player names.
     */
    public List<String> resolveTargetNames(CommandSender sender, String selector) {
        List<String> resolvedNames = new ArrayList<>();
        try {
        	// Bukkit's native selector engine does the heavy lifting
        	//logger.info("Executing selector: " + selector);
            List<Entity> entities = Bukkit.selectEntities(sender, selector);
            //logger.info("Selector found " + entities.size() + " entities");
            for (Entity entity : entities) {
                if (entity instanceof Player) {
                	//logger.info("Selector found Player Entity: " + ((Player) entity).getName());
                    resolvedNames.add(((Player) entity).getUniqueId().toString());
                }
            }
        } catch (IllegalArgumentException e) {
            // Log this or handle appropriately
        }
        return resolvedNames;
    }
}
package com.earth2me.essentials.selectors;

import org.bukkit.plugin.java.JavaPlugin;
import com.earth2me.essentials.EssentialsLogger;
import com.earth2me.essentials.selectors.command.SelectorTabCompleter;
import com.earth2me.essentials.selectors.interceptors.CommandInterceptor;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.PluginCommand;
import java.util.logging.Level;
import java.util.logging.Logger;

public class EssentialsXTargetSelectors extends JavaPlugin {

    @Override
    public void onEnable() {
        EssentialsLogger.updatePluginLogger(this);
        
        try {
            getLogger().log(Level.INFO, "Enhancing Essentials commands with selector interceptors...");
            String[] commandsToEnhance = {"tp", "tpa", "teleport", "msg", "tppos"};

            // 1. Setup Interceptors
            for (String cmdName : commandsToEnhance) {
                PluginCommand cmd = getServer().getPluginCommand(cmdName);
                if (cmd != null) {
                    // Capture the original executor and inject our interceptor
                    CommandExecutor original = cmd.getExecutor();
                    cmd.setExecutor(new CommandInterceptor(original));
                }
            }
            
            /*
            // 2. Register Tab Completer
            SelectorTabCompleter completer = new SelectorTabCompleter();
            for (String cmdName : commandsToEnhance) {
                PluginCommand cmd = getServer().getPluginCommand(cmdName);
                if (cmd != null) {
                    cmd.setTabCompleter(completer);
                }
            }
            */
            getLogger().log(Level.INFO, "Successfully enhanced Essentials commands.");
            
        } catch (Exception e) {
            getLogger().log(Level.WARNING, "Failed to enhance commands: " + e.getMessage(), e);
            e.printStackTrace();
        }
    }
    
    public static Logger getWrappedLogger() {
        try {
            return EssentialsLogger.getLoggerProvider("EssentialsJoebobUtils");
        } catch (Throwable ignored) {
            return Logger.getLogger("EssentialsJoebobUtils");
        }
    }
}
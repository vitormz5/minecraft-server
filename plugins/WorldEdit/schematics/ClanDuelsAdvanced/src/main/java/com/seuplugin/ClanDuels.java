
package com.seuplugin;

import com.seuplugin.commands.AceitarClanCommand;
import com.seuplugin.commands.DesafiarClanCommand;
import com.seuplugin.manager.ArenaManager;
import com.seuplugin.manager.DueloManager;
import org.bukkit.plugin.java.JavaPlugin;

public class ClanDuels extends JavaPlugin {
    private static ClanDuels instance;
    private DueloManager dueloManager;
    private ArenaManager arenaManager;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();

        dueloManager = new DueloManager();
        arenaManager = new ArenaManager();

        getCommand("desafiarclan").setExecutor(new DesafiarClanCommand());
        getCommand("aceitarclan").setExecutor(new AceitarClanCommand());

        getLogger().info("ClanDuels ativado com sucesso.");
    }

    public static ClanDuels getInstance() {
        return instance;
    }

    public DueloManager getDueloManager() {
        return dueloManager;
    }

    public ArenaManager getArenaManager() {
        return arenaManager;
    }
}

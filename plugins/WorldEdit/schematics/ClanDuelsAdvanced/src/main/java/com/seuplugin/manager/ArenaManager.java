
package com.seuplugin.manager;

import com.seuplugin.ClanDuels;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

public class ArenaManager {
    private Location pos1, pos2;

    public void setPos1(Location loc) {
        pos1 = loc;
        saveLocation("arena.pos1", loc);
    }

    public void setPos2(Location loc) {
        pos2 = loc;
        saveLocation("arena.pos2", loc);
    }

    public void teleportarParaArena(String clan1, String clan2) {
        for (Player p : Bukkit.getOnlinePlayers()) {
            // Substituir com verificação real do clã do jogador
            if (p.getName().contains(clan1)) p.teleport(pos1);
            if (p.getName().contains(clan2)) p.teleport(pos2);
        }
    }

    private void saveLocation(String path, Location loc) {
        FileConfiguration config = ClanDuels.getInstance().getConfig();
        config.set(path + ".world", loc.getWorld().getName());
        config.set(path + ".x", loc.getX());
        config.set(path + ".y", loc.getY());
        config.set(path + ".z", loc.getZ());
        ClanDuels.getInstance().saveConfig();
    }
}

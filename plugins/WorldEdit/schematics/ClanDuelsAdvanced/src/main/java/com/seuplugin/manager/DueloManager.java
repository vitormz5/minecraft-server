
package com.seuplugin.manager;

import com.seuplugin.model.ConviteDuelo;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;
import com.seuplugin.ClanDuels;

import java.util.HashMap;
import java.util.Map;

public class DueloManager {
    private final Map<String, ConviteDuelo> convites = new HashMap<>();

    public void adicionarConvite(String clanOrigem, ConviteDuelo convite) {
        convites.put(clanOrigem.toLowerCase(), convite);
    }

    public ConviteDuelo getConvite(String clanAlvo) {
        return convites.values().stream()
                .filter(c -> c.getAlvo().equalsIgnoreCase(clanAlvo))
                .findFirst()
                .orElse(null);
    }

    public void removerConvite(String clanOrigem) {
        convites.remove(clanOrigem.toLowerCase());
    }

    public void iniciarDuelo(ConviteDuelo convite) {
        Bukkit.broadcastMessage("§cDuelo iniciado entre §e" + convite.getOrigem() + " §ce §e" + convite.getAlvo());

        new BukkitRunnable() {
            int tempo = ClanDuels.getInstance().getConfig().getInt("battle_time");

            @Override
            public void run() {
                if (tempo <= 0) {
                    Bukkit.broadcastMessage("§eDuelo terminou! Empate!");
                    cancelar();
                    return;
                }
                tempo--;
            }
        }.runTaskTimer(ClanDuels.getInstance(), 20L, 20L);
    }
}

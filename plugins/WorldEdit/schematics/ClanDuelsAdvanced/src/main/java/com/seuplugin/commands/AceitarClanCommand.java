
package com.seuplugin.commands;

import com.seuplugin.ClanDuels;
import com.seuplugin.model.ConviteDuelo;
import com.seuplugin.manager.DueloManager;
import com.seuplugin.manager.ArenaManager;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class AceitarClanCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Somente jogadores podem usar este comando.");
            return true;
        }

        if (args.length != 1) {
            player.sendMessage("§cUse: /aceitarclan <clan>");
            return true;
        }

        String meuClan = PlaceholderAPI.setPlaceholders(player, "%yclans_tag%");
        String origemClan = args[0];

        if (meuClan == null || meuClan.isEmpty()) {
            player.sendMessage("§cVocê não está em um clã.");
            return true;
        }

        DueloManager manager = ClanDuels.getInstance().getDueloManager();
        ConviteDuelo convite = manager.getConvite(meuClan);

        if (convite == null || !convite.getOrigem().equalsIgnoreCase(origemClan)) {
            player.sendMessage("§cNenhum convite encontrado do clã informado.");
            return true;
        }

        ArenaManager arena = ClanDuels.getInstance().getArenaManager();
        arena.teleportarParaArena(convite.getOrigem(), convite.getAlvo());
        manager.iniciarDuelo(convite);

        return true;
    }
}

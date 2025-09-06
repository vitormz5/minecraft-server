
package com.seuplugin.commands;

import com.seuplugin.ClanDuels;
import com.seuplugin.model.ConviteDuelo;
import com.seuplugin.manager.DueloManager;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class DesafiarClanCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Somente jogadores podem usar este comando.");
            return true;
        }

        if (args.length == 1) {
            String meuClan = PlaceholderAPI.setPlaceholders(player, "%yclans_tag%");
            String alvoClan = args[0];

            if (meuClan == null || meuClan.isEmpty()) {
                player.sendMessage("§cVocê não está em um clã.");
                return true;
            }

            if (meuClan.equalsIgnoreCase(alvoClan)) {
                player.sendMessage("§cVocê não pode desafiar seu próprio clã.");
                return true;
            }

            DueloManager manager = ClanDuels.getInstance().getDueloManager();
            ConviteDuelo convite = new ConviteDuelo(meuClan, alvoClan, player.getName());
            manager.adicionarConvite(meuClan, convite);

            player.sendMessage("§aVocê desafiou o clã §e" + alvoClan + "§a para um duelo.");
            return true;
        } else if (args.length == 2 && args[0].equalsIgnoreCase("pos1")) {
            ClanDuels.getInstance().getArenaManager().setPos1(player.getLocation());
            player.sendMessage("§aPosição 1 da arena definida.");
            return true;
        } else if (args.length == 2 && args[0].equalsIgnoreCase("pos2")) {
            ClanDuels.getInstance().getArenaManager().setPos2(player.getLocation());
            player.sendMessage("§aPosição 2 da arena definida.");
            return true;
        }

        player.sendMessage("§cUse: /desafiarclan <clan> ou /desafiarclan pos1|pos2");
        return true;
    }
}

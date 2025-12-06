package org.example;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {

    private int time;
    private Config cfg;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        cfg = new Config(getConfig());
        time = cfg.getTime();
        startTimer();
    }

    private void startTimer() {
        Bukkit.getScheduler().runTaskTimer(this, () -> {
            time--;

            String prefix = cfg.msg("prefix");

            if (time == 180) {
                Bukkit.broadcastMessage(prefix + cfg.msg("warn_180"));
            }
            if (time == 60) {
                Bukkit.broadcastMessage(prefix + cfg.msg("warn_60"));
            }

            if (time <= 0) {
                clearEntities();
            }

        }, 20L, 20L);
    }

    private void clearEntities() {
        int removed = 0;

        for (String worldName : cfg.getWorlds()) {
            World world = Bukkit.getWorld(worldName);
            if (world == null) continue;

            for (Entity e : world.getEntities()) {
                String id = e.getType().getKey().toString();
                if (cfg.getEntities().contains(id)) {
                    e.remove();
                    removed++;
                }
            }
        }

        String msg = cfg.msg("prefix") + cfg.msg("cleared").replace("%count%", String.valueOf(removed));
        Bukkit.broadcastMessage(msg);

        time = cfg.getTime();
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String name, String[] args) {

        if (!cmd.getName().equalsIgnoreCase("ac")) return false;

        if (!(sender instanceof Player)) {
            sender.sendMessage("Command only for players.");
            return true;
        }

        Player player = (Player) sender;

        if (!player.isOp()) {
            player.sendMessage("§cУ вас нет прав для использования этой команды.");
            return true;
        }

        if (args.length == 0) {
            player.sendMessage(cfg.msg("command_usage"));
            return true;
        }

        if (args[0].equalsIgnoreCase("time")) {
            player.sendMessage(cfg.msg("time_left").replace("%time%", String.valueOf(time)));
            return true;
        }

        if (args[0].equalsIgnoreCase("clear")) {
            clearEntities();
            player.sendMessage(cfg.msg("manual_clear"));
            return true;
        }

        return false;
    }
}
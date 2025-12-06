package org.example;

import org.bukkit.configuration.file.FileConfiguration;
import java.util.List;

public class Config {

    private final FileConfiguration cfg;

    public Config(FileConfiguration cfg) {
        this.cfg = cfg;
    }

    public int getTime() {
        return cfg.getInt("time");
    }

    public List<String> getEntities() {
        return cfg.getStringList("entities");
    }

    public List<String> getWorlds() {
        return cfg.getStringList("worlds");
    }

    public String msg(String path) {
        return cfg.getString("messages." + path, "");
    }
}
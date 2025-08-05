package org.novasparkle.lightenchantments.configuration;

import lombok.experimental.UtilityClass;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.novasparkle.lightenchantments.LightEnchantments;
import org.novasparkle.lunaspring.API.configuration.Configuration;
import org.novasparkle.lunaspring.API.configuration.IConfig;

import java.util.List;
import java.util.stream.Collectors;

@UtilityClass
public class ConfigManager {
    private final IConfig config;
    static {
        config = new IConfig(LightEnchantments.getInstance());
    }
    public void reload() {
        config.reload(LightEnchantments.getInstance());
    }
    public String getString(String path) {
        return config.getString(path);
    }
    public int getInt(String path) {
        return config.getInt(path);
    }
    public ConfigurationSection getSection(String path) {
        return config.getSection(path);
    }
    public List<Material> getMaterials(String path) {
        return config.getStringList(path).stream().map(Material::valueOf).collect(Collectors.toList());
    }
    public void sendMessage(CommandSender sender, String id, String... replacements) {
        config.sendMessage(sender, id, replacements);
    }
}

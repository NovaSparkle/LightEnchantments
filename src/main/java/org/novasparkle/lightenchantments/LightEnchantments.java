package org.novasparkle.lightenchantments;

import lombok.Getter;
import lombok.SneakyThrows;
import org.bukkit.Bukkit;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.plugin.java.JavaPlugin;
import org.novasparkle.lightenchantments.enchants.TeleportEnchant;
import org.novasparkle.lightenchantments.enchants.TrenchEnchant;
import org.novasparkle.lightenchantments.enchants.listener.TeleportEnchantEvent;
import org.novasparkle.lightenchantments.enchants.listener.TrenchEnchantEvent;
import org.novasparkle.lunaspring.API.commands.LunaExecutor;
import org.novasparkle.lunaspring.LunaPlugin;

import java.lang.reflect.Field;

public final class LightEnchantments extends LunaPlugin {
    @Getter
    private static LightEnchantments instance;
    @Getter
    private TeleportEnchant teleportEnchant;
    @Getter
    private TrenchEnchant trenchEnchant;
    @Override
    public void onEnable() {
        instance = this;
        this.saveDefaultConfig();
        LunaExecutor.initialize(this);
        this.teleportEnchant = new TeleportEnchant();
        this.trenchEnchant = new TrenchEnchant();
        TeleportEnchantEvent teleportEnchantEvent = new TeleportEnchantEvent(this.teleportEnchant);
        registerListeners(teleportEnchantEvent, new TrenchEnchantEvent(this.trenchEnchant, teleportEnchantEvent));

        this.registerEnchant(new TeleportEnchant(), new TrenchEnchant());
        super.onEnable();
    }
    @SneakyThrows
    private void registerEnchant(Enchantment... enchantments) {
        Field f = Enchantment.class.getDeclaredField("acceptingNew");
        f.setAccessible(true);
        f.set(null, true);
        for (Enchantment enchantment : enchantments) {
            Enchantment.registerEnchantment(enchantment);
        }
    }
}

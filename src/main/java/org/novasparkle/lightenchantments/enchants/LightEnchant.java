package org.novasparkle.lightenchantments.enchants;

import io.papermc.paper.enchantments.EnchantmentRarity;
import lombok.Getter;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.enchantments.EnchantmentTarget;
import org.bukkit.entity.EntityCategory;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.novasparkle.lightenchantments.configuration.ConfigManager;
import org.novasparkle.lunaspring.API.util.utilities.Utils;

import java.util.Collections;
import java.util.Comparator;
import java.util.Set;

@Getter
public abstract class LightEnchant extends Enchantment {
    private final String configTag;
    public LightEnchant(@NotNull NamespacedKey key, String configTag) {
        super(key);
        this.configTag = configTag;
    }


    @Override
    public int getStartLevel() {
        return 1;
    }

    @Override
    public @NotNull EnchantmentTarget getItemTarget() {
        return EnchantmentTarget.TOOL;
    }

    @Override
    public boolean isTreasure() {
        return false;
    }

    @Override
    public boolean isCursed() {
        return false;
    }

    @Override
    public boolean conflictsWith(@NotNull Enchantment other) {
        return false;
    }

    @Override
    public boolean isTradeable() {
        return false;
    }

    @Override
    public boolean isDiscoverable() {
        return false;
    }

    @Override
    public @NotNull EnchantmentRarity getRarity() {
        return EnchantmentRarity.VERY_RARE;
    }

    @Override
    public float getDamageIncrease(int level, @NotNull EntityCategory entityCategory) {
        return 0;
    }

    @Override
    public @NotNull Set<EquipmentSlot> getActiveSlots() {
        return Collections.singleton(EquipmentSlot.HAND);
    }
    @Override
    public @NotNull String getName() {
        return ConfigManager.getString(String.format("enchants.%s.tag", this.getConfigTag()));
    }

    @Override
    public int getMaxLevel() {
        return ConfigManager.getSection(String.format("enchants.%s.levels", this.getConfigTag())).getKeys(false).stream().map(Integer::parseInt).max(Comparator.naturalOrder()).orElse(-1);
    }

    @Override
    public boolean canEnchantItem(@NotNull ItemStack item) {
        return true;
    }

    @Override
    public @NotNull Component displayName(int level) {
        String displayName = ConfigManager.getString(String.format("enchants.%s.displayName", this.getConfigTag()));
        return Component.text(Utils.color(String.format("&7%s %s", displayName, "I".repeat(level))));
    }
}

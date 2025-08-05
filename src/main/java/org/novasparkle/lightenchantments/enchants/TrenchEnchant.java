package org.novasparkle.lightenchantments.enchants;

import lombok.Getter;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.novasparkle.lightenchantments.configuration.ConfigManager;

import java.util.List;
@Getter
public class TrenchEnchant extends LightEnchant {
    private final List<Material> axeAllowed;
    private final List<Material> pickaxeAllowed;
    public TrenchEnchant() {
        super(NamespacedKey.minecraft("trench"), "trench");
        this.axeAllowed = ConfigManager.getMaterials(String.format("enchants.%s.allowed-blocks-axe", this.getConfigTag()));
        this.pickaxeAllowed = ConfigManager.getMaterials(String.format("enchants.%s.allowed-blocks-pickaxe", this.getConfigTag()));
    }
}

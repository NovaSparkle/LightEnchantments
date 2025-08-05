package org.novasparkle.lightenchantments.enchants;

import net.kyori.adventure.text.Component;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.novasparkle.lightenchantments.configuration.ConfigManager;
import org.novasparkle.lunaspring.API.util.utilities.Utils;

import java.util.Collections;
import java.util.Comparator;

public class TeleportEnchant extends LightEnchant {
    public TeleportEnchant() {
        super(NamespacedKey.minecraft("telepathy"), "telepathy");
    }
}

package org.novasparkle.lightenchantments.command;

import com.google.common.collect.Lists;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.novasparkle.lightenchantments.LightEnchantments;
import org.novasparkle.lightenchantments.configuration.ConfigManager;
import org.novasparkle.lightenchantments.enchants.LightEnchant;
import org.novasparkle.lunaspring.API.commands.LunaCompleter;
import org.novasparkle.lunaspring.API.commands.ZeroArgCommand;
import org.novasparkle.lunaspring.API.commands.annotations.Check;
import org.novasparkle.lunaspring.API.commands.annotations.SubCommand;
import org.novasparkle.lunaspring.API.util.utilities.LunaMath;
import org.novasparkle.lunaspring.API.util.utilities.Utils;

import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@SubCommand(appliedCommand = "le", commandIdentifiers = "enchant")
@Check(permissions = "le.enchant", flags = ZeroArgCommand.AccessFlag.PLAYER_ONLY)
public class EnchantSubCommand implements LunaCompleter {
    @Override
    public void invoke(CommandSender sender, String[] args) {
        Player player = (Player) sender;
        ItemStack item = player.getInventory().getItemInMainHand();
        if (item.getType().equals(Material.AIR)) {
            ConfigManager.sendMessage(player, "enchant.enchantNotFound");
            return;
        }
        int level = Integer.parseInt(args[2]);
        LightEnchant enchantment = (LightEnchant) Enchantment.getByKey(NamespacedKey.minecraft(args[1]));
        if (enchantment != null) {
            ItemMeta itemMeta = item.getItemMeta();
            List<Component> lore = itemMeta.lore();
            if (lore == null) lore = new ArrayList<>();

            if (item.containsEnchantment(enchantment)) {
                lore.remove(enchantment.displayName(item.getEnchantmentLevel(enchantment)));
                item.removeEnchantment(enchantment);
            }

            lore.add(enchantment.displayName(level));
            itemMeta.lore(lore);
            item.setItemMeta(itemMeta);
            item.addUnsafeEnchantment(enchantment, level);
            player.getInventory().setItemInMainHand(item);
            ConfigManager.sendMessage(player, "enchant.onEnchant", "enchant-%-" + ((TextComponent) enchantment.displayName(level)).content());

        }
    }

    @Override
    public List<String> tabComplete(CommandSender sender, List<String> args) {
        switch (args.size()) {
            case 1 -> {
                return Lists.newArrayList(ConfigManager.getSection("enchants").getKeys(false));
            }
            case 2 -> {
                return Lists.newArrayList("1", "2", "3", "4", "5");
            }
            default -> {
                return null;
            }
        }
    }
}

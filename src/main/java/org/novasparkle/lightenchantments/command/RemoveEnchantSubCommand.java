package org.novasparkle.lightenchantments.command;

import com.google.common.collect.Lists;
import net.kyori.adventure.text.Component;
import org.bukkit.NamespacedKey;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.novasparkle.lightenchantments.configuration.ConfigManager;
import org.novasparkle.lightenchantments.enchants.LightEnchant;
import org.novasparkle.lunaspring.API.commands.LunaCompleter;
import org.novasparkle.lunaspring.API.commands.ZeroArgCommand;
import org.novasparkle.lunaspring.API.commands.annotations.Check;
import org.novasparkle.lunaspring.API.commands.annotations.LunaCommand;
import org.novasparkle.lunaspring.API.commands.annotations.LunaHandler;
import org.novasparkle.lunaspring.API.commands.annotations.SubCommand;

import java.util.ArrayList;
import java.util.List;

@SubCommand(appliedCommand = "le", commandIdentifiers = "unenchant")
@Check(flags = ZeroArgCommand.AccessFlag.PLAYER_ONLY, permissions = "le.unenchant")
public class RemoveEnchantSubCommand implements LunaCompleter {


    @Override
    public void invoke(CommandSender sender, String[] args) {
        Player player = (Player) sender;
        ItemStack item = player.getInventory().getItemInMainHand();
        LightEnchant enchantment = (LightEnchant) Enchantment.getByKey(NamespacedKey.minecraft(args[1]));
        if (enchantment != null && item.containsEnchantment(enchantment)) {
            ItemMeta itemMeta = item.getItemMeta();
            List<Component> lore = itemMeta.lore();
            if (lore == null) lore = new ArrayList<>();

            lore.remove(enchantment.displayName(item.getEnchantmentLevel(enchantment)));
            itemMeta.lore(lore);
            item.setItemMeta(itemMeta);

            item.removeEnchantment(enchantment);
            player.getInventory().setItemInMainHand(item);
            ConfigManager.sendMessage(player, "remove.removeEnchant");

        } else ConfigManager.sendMessage(player, "remove.enchantNotFound");
    }
    @Override
    public List<String> tabComplete(CommandSender sender, List<String> args) {
        if (args.size() == 1) {
            return Lists.newArrayList(ConfigManager.getSection("enchants").getKeys(false));
        }
        return null;
    }
}

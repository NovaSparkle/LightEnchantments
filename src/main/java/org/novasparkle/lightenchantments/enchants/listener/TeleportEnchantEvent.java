package org.novasparkle.lightenchantments.enchants.listener;

import lombok.Getter;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;
import org.novasparkle.lightenchantments.configuration.ConfigManager;
import org.novasparkle.lightenchantments.enchants.TeleportEnchant;
import org.novasparkle.lunaspring.API.commands.annotations.LunaHandler;
import org.novasparkle.lunaspring.API.util.utilities.LunaMath;

import java.util.Collection;
import java.util.Collections;
@Getter
public class TeleportEnchantEvent implements Listener {
    private final TeleportEnchant enchant;

    public TeleportEnchantEvent(TeleportEnchant enchant) {
        this.enchant = enchant;
    }
    public boolean checkChance(Player player) {
        int level = player.getInventory().getItemInMainHand().getEnchantmentLevel(this.enchant);
        int chance = ConfigManager.getInt(String.format("enchants.telepathy.levels.%d.chance", level));
        return LunaMath.getRandomInt(0, 100) <= chance && player.getInventory().firstEmpty() > -1;
    }
    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        Player player = event.getPlayer();
        ItemStack mainHand = player.getInventory().getItemInMainHand();
        if (mainHand.hasItemMeta() && mainHand.containsEnchantment(this.enchant)) {
            if (this.checkChance(player)) {
                Collection<ItemStack> drops = event.getBlock().getDrops(mainHand);
                drops.forEach(item -> player.getInventory().addItem(item));
                event.setDropItems(false);
            }
        }
    }
}

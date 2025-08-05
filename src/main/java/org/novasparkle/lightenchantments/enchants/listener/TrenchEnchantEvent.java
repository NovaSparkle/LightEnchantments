package org.novasparkle.lightenchantments.enchants.listener;

import com.destroystokyo.paper.event.block.BlockDestroyEvent;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockDropItemEvent;
import org.bukkit.event.entity.ItemSpawnEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;
import org.novasparkle.lightenchantments.LightEnchantments;
import org.novasparkle.lightenchantments.configuration.ConfigManager;
import org.novasparkle.lightenchantments.enchants.LightEnchant;
import org.novasparkle.lightenchantments.enchants.TrenchEnchant;
import org.novasparkle.lunaspring.API.util.utilities.LunaMath;

import java.util.HashSet;
import java.util.Set;


public class TrenchEnchantEvent implements Listener {
    private final TrenchEnchant enchant;
    private final TeleportEnchantEvent event;

    public TrenchEnchantEvent(TrenchEnchant enchant, TeleportEnchantEvent event) {
        this.enchant = enchant;
        this.event = event;
    }

    @EventHandler
    private void onBreak(BlockBreakEvent event) {
        Player player = event.getPlayer();
        ItemStack item = player.getInventory().getItemInMainHand();


        if (item.hasItemMeta() && item.containsEnchantment(enchant)) {
            int level = item.getEnchantmentLevel(enchant);
            int chance = ConfigManager.getInt(String.format("enchants.%s.levels.%d.chance", enchant.getConfigTag(), level));

            if (LunaMath.getRandomInt(0, 100) <= chance) {
                String area = ConfigManager.getString(String.format("enchants.%s.levels.%d.area", enchant.getConfigTag(), level));
                int x = Integer.parseInt(area.split("x")[0]);
                if (x > 1) {
                    x = (x - 1) / 2;
                }
                int y = Integer.parseInt(area.split("x")[1]);
                if (y > 1) {
                    y = (y - 1) / 2;
                }
                int z = Integer.parseInt(area.split("x")[2]);
                if (z > 1) {
                    z = (z - 1) / 2;
                }

                Block centerBlock = event.getBlock();
                boolean teleporter = item.containsEnchantment(this.event.getEnchant()) && this.event.checkChance(event.getPlayer());
                for (int i = -x; i <= x; i++) {
                    for (int j = -y; j <= y; j++) {
                        for (int k = -z; k <= z; k++) {
                            Block block = centerBlock.getRelative(i, j, k);

                            if (block.getType() != Material.AIR && !block.getLocation().equals(centerBlock.getLocation()) &&
                                    (item.getType().name().endsWith("_AXE") && enchant.getAxeAllowed().contains(block.getType()) ||
                                            item.getType().name().endsWith("_PICKAXE") && enchant.getPickaxeAllowed().contains(block.getType()))) {

                                if (teleporter) {

                                    block.getWorld().spawnParticle(Particle.BLOCK_CRACK, block.getLocation().clone().add(0.5, 0.5, 0.5), 15, block.getBlockData());
                                    block.getDrops(player.getInventory().getItemInMainHand()).forEach(itemStack -> player.getInventory().addItem(itemStack));
                                    block.setType(Material.AIR);
                                } else {
                                    block.breakNaturally();
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

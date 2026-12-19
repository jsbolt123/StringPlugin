package me.string;

import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.plugin.java.JavaPlugin;

public class StringPlugin extends JavaPlugin {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!command.getName().equalsIgnoreCase("string")) {
            return false;
        }
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players can use /string.");
            return true;
        }

        PlayerInventory inv = player.getInventory();
        int filled = 0;
        // Slots 0-35 = hotbar + main inventory (armor and off-hand are left alone)
        for (int i = 0; i < 36; i++) {
            ItemStack item = inv.getItem(i);
            if (item == null || item.getType() == Material.AIR) {
                inv.setItem(i, new ItemStack(Material.STRING, Material.STRING.getMaxStackSize()));
                filled++;
            }
        }
        player.sendMessage("Filled " + filled + " empty slot" + (filled == 1 ? "" : "s") + " with string.");
        return true;
    }
}

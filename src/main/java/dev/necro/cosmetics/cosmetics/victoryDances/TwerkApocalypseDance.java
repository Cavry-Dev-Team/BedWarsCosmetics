package dev.necro.cosmetics.cosmetics.victoryDances;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.victoryDances.VictoryDanceCosmetic;
import dev.necro.cosmetics.util.Cuboid;
import dev.necro.cosmetics.util.MathUtil;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.scheduler.BukkitRunnable;

public class TwerkApocalypseDance extends VictoryDanceCosmetic {
    public String getDisplayName() {
        return "Twerk Apocalypse";
    }

    public List<String> getDescription() {
        return Arrays.asList("&7Spawn tons more of yourself and", "&7have them twerk");
    }

    public ItemStack getIcon() {
        ItemStack boots = new ItemStack(Material.LEATHER_BOOTS);
        LeatherArmorMeta meta = (LeatherArmorMeta)boots.getItemMeta();
        meta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
        meta.setColor(Color.fromRGB(255, 0, 85));
        boots.setItemMeta(meta);
        return boots;
    }

    public int getPrice() {
        return 100000;
    }

    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.LEGENDARY;
    }

    public int getId() {
        return 21;
    }

    public void runEffect(Player player) {
        Location location = player.getLocation();
        final List<NPC> npcs = new ArrayList();
        List<Block> freeBlocks = this.getFreeBlocks(location);

        for(int i = 0; i < 20; ++i) {
            location.setPitch(0.0F);
            NPC npc = Cosmetics.getNPCRegistry().createNPC(EntityType.PLAYER, player.getPlayerListName());
            Location loc = ((Block)freeBlocks.get((new Random()).nextInt(freeBlocks.size()))).getLocation();
            loc.setYaw((float)MathUtil.getRandom(0.0D, 360.0D));
            npc.spawn(loc);
            npcs.add(npc);
        }

        (new BukkitRunnable() {
            int time = 20;

            public void run() {
                if (this.time <= 0) {
                    npcs.forEach(NPC::destroy);
                    npcs.clear();
                    this.cancel();
                } else {
                    Iterator var1 = npcs.iterator();

                    while(var1.hasNext()) {
                        NPC npc = (NPC)var1.next();
                        if (npc != null) {
                            Player p = (Player)npc.getEntity();
                            p.setSneaking(!p.isSneaking());
                        }
                    }

                    --this.time;
                }
            }
        }).runTaskTimer(Cosmetics.getInstance(), 0L, 10L);
    }

    public List<Block> getFreeBlocks(Location location) {
        return (List)(new Cuboid(location, 20)).getAirBlocks().stream().filter((b) -> {
            return !b.getLocation().clone().subtract(0.0D, 0.1D, 0.0D).getBlock().getType().equals(Material.AIR);
        }).filter((b) -> {
            return b.getLocation().clone().add(0.0D, 1.0D, 0.0D).getBlock().getType().equals(Material.AIR);
        }).filter((b) -> {
            return b.getLocation().clone().add(1.0D, 0.0D, 0.0D).getBlock().getType().equals(Material.AIR);
        }).filter((b) -> {
            return b.getLocation().clone().add(0.0D, 0.0D, 1.0D).getBlock().getType().equals(Material.AIR);
        }).filter((b) -> {
            return b.getLocation().clone().subtract(1.0D, 0.0D, 1.0D).getBlock().getType().equals(Material.AIR);
        }).filter((b) -> {
            return b.getLocation().clone().add(1.0D, 0.0D, 0.0D).getBlock().getType().equals(Material.AIR);
        }).filter((b) -> {
            return b.getLocation().clone().subtract(0.0D, 0.0D, 1.0D).getBlock().getType().equals(Material.AIR);
        }).filter((b) -> {
            return b.getLocation().clone().subtract(1.0D, 0.0D, 1.0D).getBlock().getType().equals(Material.AIR);
        }).collect(Collectors.toList());
    }
}
 
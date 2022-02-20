package dev.necro.cosmetics.util;

import dev.necro.cosmetics.api.cosmetics.shopkeeperSkins.SkinInformation;
import dev.necro.cosmetics.Cosmetics;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.trait.Gravity;
import net.citizensnpcs.trait.HologramTrait;
import net.citizensnpcs.trait.LookClose;
import net.citizensnpcs.trait.SkinTrait;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;

public class CitizensUtil {
    private CitizensUtil() {
    }

    public static void setSkin(NPC npc, SkinInformation skin) {
        SkinTrait skinTrait = (SkinTrait)npc.getOrAddTrait(SkinTrait.class);
        skinTrait.setSkinPersistent(skin.getUuid(), skin.getSignature(), skin.getValue());
    }

    public static void addShopkeeperSettings(NPC npc) {
        ((LookClose)npc.getOrAddTrait(LookClose.class)).lookClose(true);
        ((Gravity)npc.getOrAddTrait(Gravity.class)).setEnabled(false);
        npc.data().setPersistent("silent-sounds", (Object)true);
        npc.data().setPersistent("ambient-sound", (Object)"");
        npc.data().setPersistent("death-sound", (Object)"");
        npc.data().setPersistent("hurt-sound", (Object)"");
    }

    public static void addHolo(NPC npc, String ... s) {
        HologramTrait holo = (HologramTrait)npc.getOrAddTrait(HologramTrait.class);
        holo.setLineHeight(0.25);
        for (String st : s) {
            holo.addLine(st);
        }
    }

    public static void addMetadata(NPC npc, String key, Object value) {
        npc.getEntity().setMetadata(key, (MetadataValue)new FixedMetadataValue((Plugin)Cosmetics.getInstance(), value));
    }
}


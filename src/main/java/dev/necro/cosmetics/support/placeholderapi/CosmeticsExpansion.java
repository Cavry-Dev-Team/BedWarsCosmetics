package dev.necro.cosmetics.support.placeholderapi;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticType;
import dev.necro.cosmetics.api.cosmetics.bedDestroys.BedDestroyCosmetic;
import dev.necro.cosmetics.api.cosmetics.deathCries.DeathCryEffect;
import dev.necro.cosmetics.api.cosmetics.finalKill.FinalKillCosmetic;
import dev.necro.cosmetics.api.cosmetics.killMessages.KillMessageCosmetic;
import dev.necro.cosmetics.api.cosmetics.projectileTrails.ProjectileTrailCosmetic;
import dev.necro.cosmetics.api.cosmetics.shopkeeperSkins.ShopkeeperSkinCosmetic;
import dev.necro.cosmetics.api.cosmetics.spray.SprayCosmetic;
import dev.necro.cosmetics.api.cosmetics.victoryDances.VictoryDanceCosmetic;
import dev.necro.cosmetics.api.database.PlayerData;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class CosmeticsExpansion
extends PlaceholderExpansion {
    @NotNull
    public String getIdentifier() {
        return "bwc";
    }

    @NotNull
    public String getAuthor() {
        return "Necro & JektDV";
    }

    @NotNull
    public String getVersion() {
        return Cosmetics.getInstance().getDescription().getVersion();
    }

    public String onPlaceholderRequest(Player player, @NotNull String label) {
        PlayerData pd = Cosmetics.getPlayerData(player);
        switch (label) {
            case "bed_destroys": {
                return this.getOwned(pd, CosmeticType.BED_DESTROY) + "/" + BedDestroyCosmetic.getBedDestroyEffects().size();
            }
            case "final_kills": {
                return this.getOwned(pd, CosmeticType.FINAL_KILL) + "/" + FinalKillCosmetic.getFinalKillEffects().size();
            }
            case "victory_dances": {
                return this.getOwned(pd, CosmeticType.VICTORY_DANCE) + "/" + VictoryDanceCosmetic.getVictoryDances().size();
            }
            case "death_cries": {
                return this.getOwned(pd, CosmeticType.DEATH_CRY) + "/" + DeathCryEffect.getDeathCryEffects().size();
            }
            case "sprays": {
                return this.getOwned(pd, CosmeticType.SPRAY) + "/" + SprayCosmetic.getSprayCosmetics().size();
            }
            case "kill_messages": {
                return this.getOwned(pd, CosmeticType.KILL_MESSAGE) + "/" + KillMessageCosmetic.getKillMessageCosmetics().size();
            }
            case "projectile_trails": {
                return this.getOwned(pd, CosmeticType.PROJECTILE_TRAIL) + "/" + ProjectileTrailCosmetic.getProjectileTrails().size();
            }
            case "shopkeeper_skins": {
                return this.getOwned(pd, CosmeticType.SHOPKEEPER_SKIN) + "/" + ShopkeeperSkinCosmetic.getShopkeeperSkins().size();
            }
            case "bed_destroys_selected": {
                return this.getSelected(pd, CosmeticType.BED_DESTROY);
            }
            case "final_kills_selected": {
                return this.getSelected(pd, CosmeticType.FINAL_KILL);
            }
            case "victory_dances_selected": {
                return this.getSelected(pd, CosmeticType.VICTORY_DANCE);
            }
            case "death_cries_selected": {
                return this.getSelected(pd, CosmeticType.DEATH_CRY);
            }
            case "sprays_selected": {
                return this.getSelected(pd, CosmeticType.SPRAY);
            }
            case "kill_message_selected": {
                return this.getSelected(pd, CosmeticType.KILL_MESSAGE);
            }
            case "projectile_trail_selected": {
                return this.getSelected(pd, CosmeticType.PROJECTILE_TRAIL);
            }
            case "shopkeeper_skin_selected": {
                return this.getSelected(pd, CosmeticType.SHOPKEEPER_SKIN);
            }
        }
        return "PLACEHOLDER_NOT_FOUND";
    }

    public int getOwned(PlayerData data, CosmeticType type) {
        if (!data.getOwnedCosmetics().containsKey(type.getId())) {
            return 0;
        }
        return data.getOwnedCosmetics().get(type.getId()).size();
    }

    public String getSelected(PlayerData data, CosmeticType type) {
        int id = data.getSelectedCosmetic(type);
        switch (type) {
            case PROJECTILE_TRAIL: {
                if (id == 0) {
                    return "NONE";
                }
                if (id == -1) {
                    return "Random Projectile Trail";
                }
                return ProjectileTrailCosmetic.getById(id).getDisplayName();
            }
            case VICTORY_DANCE: {
                if (id == -1) {
                    return "NONE";
                }
                if (id == 0) {
                    return "Random Victory Dance";
                }
                return VictoryDanceCosmetic.getById(id).getDisplayName();
            }
            case FINAL_KILL: {
                if (id == -1) {
                    return "NONE";
                }
                if (id == 0) {
                    return "Random Final Kill Effect";
                }
                return FinalKillCosmetic.getById(id).getDisplayName();
            }
            case SPRAY: {
                if (id == 0) {
                    return "Random Spray";
                }
                return SprayCosmetic.getById(id).getDisplayName();
            }
            case DEATH_CRY: {
                if (id == -1) {
                    return "NONE";
                }
                if (id == 0) {
                    return "Random Death Cry";
                }
                return DeathCryEffect.getById(id).getDisplayName();
            }
            case SHOPKEEPER_SKIN: {
                if (id == 0) {
                    return "Random Shopkeeper Skin";
                }
                return ShopkeeperSkinCosmetic.getById(id).getDisplayName();
            }
            case KILL_MESSAGE: {
                if (id == -1) {
                    return "NONE";
                }
                if (id == 0) {
                    return "Random Kill Messages";
                }
                return KillMessageCosmetic.getById(id).getDisplayName();
            }
            case BED_DESTROY: {
                if (id == -1) {
                    return "NONE";
                }
                if (id == 0) {
                    return "Random Bed Destroy";
                }
                return BedDestroyCosmetic.getById(id).getDisplayName();
            }
        }
        return "NOT_AVAILABLE";
    }
}


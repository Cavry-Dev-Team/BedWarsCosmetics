// Decompiled with: FernFlower
// Class Version: 8
package dev.necro.cosmetics.cosmetics;

import java.util.Arrays;
import java.util.Collections;

import dev.necro.cosmetics.cosmetics.finalKillEffects.FireworksEffect;
import dev.necro.cosmetics.cosmetics.finalKillEffects.SquidMissileEffect;
import dev.necro.cosmetics.cosmetics.finalKillEffects.TornadoEffect;
import dev.necro.cosmetics.cosmetics.shopkeeperSkins.data.NPCData;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.bedDestroys.BedDestroyCosmetic;
import dev.necro.cosmetics.api.cosmetics.deathCries.DeathCryEffect;
import dev.necro.cosmetics.api.cosmetics.finalKill.FinalKillCosmetic;
import dev.necro.cosmetics.api.cosmetics.killMessages.KillMessageCosmetic;
import dev.necro.cosmetics.api.cosmetics.projectileTrails.ProjectileTrailCosmetic;
import dev.necro.cosmetics.api.cosmetics.shopkeeperSkins.ShopkeeperEntity;
import dev.necro.cosmetics.api.cosmetics.shopkeeperSkins.ShopkeeperPlayer;
import dev.necro.cosmetics.api.cosmetics.shopkeeperSkins.ShopkeeperPlayerSkin;
import dev.necro.cosmetics.api.cosmetics.shopkeeperSkins.ShopkeeperSkinCosmetic;
import dev.necro.cosmetics.api.cosmetics.shopkeeperSkins.SkinInformation;
import dev.necro.cosmetics.api.cosmetics.spray.SprayCosmetic;
import dev.necro.cosmetics.api.cosmetics.victoryDances.VictoryDanceCosmetic;
import dev.necro.cosmetics.cosmetics.bedDestroyEffects.BedBugsEffect;
import dev.necro.cosmetics.cosmetics.bedDestroyEffects.BlizzardEffect;
import dev.necro.cosmetics.cosmetics.bedDestroyEffects.EggsplosionEffect;
import dev.necro.cosmetics.cosmetics.bedDestroyEffects.FishyEffect;
import dev.necro.cosmetics.cosmetics.bedDestroyEffects.GhostEffect;
import dev.necro.cosmetics.cosmetics.bedDestroyEffects.LadyBugEffect;
import dev.necro.cosmetics.cosmetics.bedDestroyEffects.LavaExplosionEffect;
import dev.necro.cosmetics.cosmetics.bedDestroyEffects.LightningEffect;
import dev.necro.cosmetics.cosmetics.bedDestroyEffects.PigMissileEffect;
import dev.necro.cosmetics.cosmetics.bedDestroyEffects.PigsplosionEffect;
import dev.necro.cosmetics.cosmetics.bedDestroyEffects.PresentEffect;
import dev.necro.cosmetics.cosmetics.bedDestroyEffects.PumpkinExplosionEffect;
import dev.necro.cosmetics.cosmetics.bedDestroyEffects.ThiefEffect;
import dev.necro.cosmetics.cosmetics.deathCryEffects.ArcadeSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.AwwSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.BatSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.BazingaSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.BurpSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.DeflatedToySound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.DingSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.DinosaurSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.DousedLanternSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.DragonRoarSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.DryBonesSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.EndermanSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.EnergySound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.FireballSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.FireworkSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.GoneSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.GrumbleSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.GrumpyVillagerSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.HowlSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.MiracleSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.MonsterBurpSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.PigSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.PlopSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.RageSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.RobotMouseSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.SadMooSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.SadPuppySound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.ScurrySound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.SniffSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.SplashSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.SqueakSound;
import dev.necro.cosmetics.cosmetics.deathCryEffects.SquealSound;
import dev.necro.cosmetics.cosmetics.finalKillEffects.BatcruxEffect;
import dev.necro.cosmetics.cosmetics.finalKillEffects.BeefEverywhereEffect;
import dev.necro.cosmetics.cosmetics.finalKillEffects.BlackMarkEffect;
import dev.necro.cosmetics.cosmetics.finalKillEffects.BloodExplosionEffect;
import dev.necro.cosmetics.cosmetics.finalKillEffects.BunnyExplosionEffect;
import dev.necro.cosmetics.cosmetics.finalKillEffects.CampfireEffect;
import dev.necro.cosmetics.cosmetics.finalKillEffects.ChickenTowerEffect;
import dev.necro.cosmetics.cosmetics.finalKillEffects.CookieFountainEffect;
import dev.necro.cosmetics.cosmetics.finalKillEffects.CowRocketEffect;
import dev.necro.cosmetics.cosmetics.finalKillEffects.GiftExplosionEffect;
import dev.necro.cosmetics.cosmetics.finalKillEffects.HatchingEggsEffect;
import dev.necro.cosmetics.cosmetics.finalKillEffects.HeartAuraEffect;
import dev.necro.cosmetics.cosmetics.finalKillEffects.LightningStrike;
import dev.necro.cosmetics.cosmetics.finalKillEffects.PinataEffect;
import dev.necro.cosmetics.cosmetics.finalKillEffects.PumpkinPopperEffect;
import dev.necro.cosmetics.cosmetics.finalKillEffects.RainParadeEffect;
import dev.necro.cosmetics.cosmetics.finalKillEffects.ShatteredEffect;
import dev.necro.cosmetics.cosmetics.finalKillEffects.SnowplosionEffect;
import dev.necro.cosmetics.cosmetics.finalKillEffects.SpiritEffect;
import dev.necro.cosmetics.cosmetics.finalKillEffects.TntEffect;
import dev.necro.cosmetics.cosmetics.killMessages.BbqMessage;
import dev.necro.cosmetics.cosmetics.killMessages.BuzzMessage;
import dev.necro.cosmetics.cosmetics.killMessages.CelebratoryMessage;
import dev.necro.cosmetics.cosmetics.killMessages.DramaticMessage;
import dev.necro.cosmetics.cosmetics.killMessages.EggyMessage;
import dev.necro.cosmetics.cosmetics.killMessages.FireMessage;
import dev.necro.cosmetics.cosmetics.killMessages.GloriousMessage;
import dev.necro.cosmetics.cosmetics.killMessages.HonourableMessage;
import dev.necro.cosmetics.cosmetics.killMessages.LiterallySpookyMessage;
import dev.necro.cosmetics.cosmetics.killMessages.LoveMessage;
import dev.necro.cosmetics.cosmetics.killMessages.MemedMessage;
import dev.necro.cosmetics.cosmetics.killMessages.NobleMessage;
import dev.necro.cosmetics.cosmetics.killMessages.OinkMessage;
import dev.necro.cosmetics.cosmetics.killMessages.OxdMessage;
import dev.necro.cosmetics.cosmetics.killMessages.PirateMessage;
import dev.necro.cosmetics.cosmetics.killMessages.PrimalMessage;
import dev.necro.cosmetics.cosmetics.killMessages.SantaWorkshopMessage;
import dev.necro.cosmetics.cosmetics.killMessages.SnowStormMessage;
import dev.necro.cosmetics.cosmetics.killMessages.SqueakMessage;
import dev.necro.cosmetics.cosmetics.killMessages.ToTheMoonMessage;
import dev.necro.cosmetics.cosmetics.killMessages.TriumphMessage;
import dev.necro.cosmetics.cosmetics.killMessages.WesternMessage;
import dev.necro.cosmetics.cosmetics.killMessages.WoofWoofMessage;
import dev.necro.cosmetics.cosmetics.killMessages.WrappedUpMessage;
import dev.necro.cosmetics.cosmetics.projectileTrails.AngryVillagerProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.BeeProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.BlackSmokeProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.BlueDustProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.BoneProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.CheeseProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.EnderProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.FireProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.FireworkProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.GreenStarProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.HeartsProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.IceColdProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.JackOLanternProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.LavaProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.LeatherProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.LunarDustProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.MagicProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.MerryProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.NotesProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.PeepProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.PotionProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.PresentProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.PumpkinPieProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.PurpleDustProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.RainbowProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.RainyProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.RandomProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.RedDustProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.RocketProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.SlimeProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.SnowballRainProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.TinselProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.WaterProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.WhiteSmokeProjectile;
import dev.necro.cosmetics.cosmetics.projectileTrails.WingmanProjectile;
import dev.necro.cosmetics.cosmetics.victoryDances.AnvilRainDance;
import dev.necro.cosmetics.cosmetics.victoryDances.ColdSnapDance;
import dev.necro.cosmetics.cosmetics.victoryDances.DragonRiderDance;
import dev.necro.cosmetics.cosmetics.victoryDances.FanbaseDance;
import dev.necro.cosmetics.cosmetics.victoryDances.FireworksDance;
import dev.necro.cosmetics.cosmetics.victoryDances.MeteorShowerDance;
import dev.necro.cosmetics.cosmetics.victoryDances.NightShiftDance;
import dev.necro.cosmetics.cosmetics.victoryDances.RainingPigsDance;
import dev.necro.cosmetics.cosmetics.victoryDances.ToyStickDance;
import dev.necro.cosmetics.cosmetics.victoryDances.TwerkApocalypseDance;
import dev.necro.cosmetics.cosmetics.victoryDances.WitherRiderDance;
import dev.necro.cosmetics.cosmetics.victoryDances.YeehawDance;
import dev.necro.cosmetics.util.ItemBuilder;
import dev.necro.cosmetics.util.SkullUtil;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;

public class CosmeticsManager {
    private static boolean loaded = false;

    private CosmeticsManager() {
    }

    public static void loadCosmetics() {
        if (!loaded) {
            Cosmetics.getLog().info("Starting to load cosmetics.");
            loadProjectileTrails();
            loadVictoryDances();
            loadFinalKillEffects();
            if (!Bukkit.getWorlds().isEmpty()) {
                loadSprays();
            }

            loadDeathCries();
            loadShopkeeperSkins();
            loadKillMessages();
            loadBedDestroyEffect();
            Cosmetics.getLog().info("All cosmetics has been loaded.");
            loaded = true;
        }
    }

    private static void loadProjectileTrails() {
        Cosmetics.getLog().info("Starting to load Projectile Trails.");
        Arrays.asList(new SlimeProjectile(), new EnderProjectile(), new LavaProjectile(), new PotionProjectile(), new WaterProjectile(), new BlackSmokeProjectile(), new WhiteSmokeProjectile(), new NotesProjectile(), new BlueDustProjectile(), new RedDustProjectile(), new PurpleDustProjectile(), new LunarDustProjectile(), new FireProjectile(), new MagicProjectile(), new GreenStarProjectile(), new AngryVillagerProjectile(), new FireworkProjectile(), new BoneProjectile(), new PumpkinPieProjectile(), new SnowballRainProjectile(), new RainyProjectile(), new RocketProjectile(), new LeatherProjectile(), new IceColdProjectile(), new HeartsProjectile(), new RainbowProjectile(), new BeeProjectile(), new RandomProjectile(), new JackOLanternProjectile(), new WingmanProjectile(), new MerryProjectile(), new TinselProjectile(), new PresentProjectile(), new PeepProjectile(), new CheeseProjectile()).forEach(ProjectileTrailCosmetic::register);
        Cosmetics.getLog().info("Projectile Trails has been loaded.");
    }

    private static void loadVictoryDances() {
        Cosmetics.getLog().info("Starting to load Victory Dances.");
        Arrays.asList(new AnvilRainDance(), new FireworksDance(), new ColdSnapDance(), new YeehawDance(), new FanbaseDance(), new DragonRiderDance(), new TwerkApocalypseDance(), new RainingPigsDance(), new WitherRiderDance(), new NightShiftDance(), new MeteorShowerDance(), new ToyStickDance()).forEach(VictoryDanceCosmetic::register);
        Cosmetics.getLog().info("Victory Dances has been loaded");
    }

    private static void loadFinalKillEffects() {
        Cosmetics.getLog().info("Starting to load Final Kill Effects.");
        Arrays.asList(new SquidMissileEffect(), new FireworksEffect(), new LightningStrike(), new TntEffect(), new HeartAuraEffect(), new CookieFountainEffect(), new ChickenTowerEffect(), new BunnyExplosionEffect(), new CampfireEffect(), new BeefEverywhereEffect(), new TornadoEffect(), new BlackMarkEffect(), new SpiritEffect(), new HatchingEggsEffect(), new CowRocketEffect(), new PinataEffect(), new SnowplosionEffect(), new ShatteredEffect(), new RainParadeEffect(), new GiftExplosionEffect(), new BatcruxEffect(), new PumpkinPopperEffect(), new BloodExplosionEffect()).forEach(FinalKillCosmetic::register);
        Cosmetics.getLog().info("Final Kill Effects has been loaded.");
    }

    public static void loadSprays() {
        Cosmetics.getLog().info("Starting to load Sprays.");
        Arrays.asList(new SprayCosmetic(-1, "Hypixel Logo", Arrays.asList("&7Select the Hypixel", "&7Logo Spray. This change", "&7is cosmetic."), new ItemStack(Material.GOLD_BOOTS), 0, CosmeticRarity.COMMON, "pictures/wonderlands.png"), new SprayCosmetic(1, "Cats", Arrays.asList("&7Select the Cats Spray", "&7This change is cosmetic."), (new ItemBuilder(Material.MONSTER_EGG)).setData(98).build(), 5000, CosmeticRarity.COMMON, "pictures/cats.png"), new SprayCosmetic(2, "Sleepy Street", Arrays.asList("&7Select the Sleepy", "&7Street Spray. This change", "&7is cosmetic."), SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNGQ1NWMzMmFjYWNlNzY2ZjljOTRiNDNkMmEzNzYyMWViODVlMDdjMDlkZWJlNWUzM2UwZTBiMzIxZDI3MDkxMiJ9fX0="), 5000, CosmeticRarity.COMMON, "pictures/sleepy_street.png"), new SprayCosmetic(3, "Angel", Arrays.asList("&7Select the Angel Spray", "&7This change is cosmetic."), SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2UxZGViYzczMjMxZjhlZDRiNjlkNWMzYWMxYjFmMThmMzY1NmE4OTg4ZTIzZjJlMWJkYmM0ZTg1ZjZkNDZhIn19fQ=="), 5000, CosmeticRarity.COMMON, "pictures/angel.png"), new SprayCosmetic(4, "Sunflower", Arrays.asList("&7Select the Sunflower", "&7Spray. This change is cosmetic."), new ItemStack(Material.DOUBLE_PLANT), 5000, CosmeticRarity.COMMON, "pictures/sunflower.png"), new SprayCosmetic(5, "Nightfall", Arrays.asList("&7Select the Nightfall Spray.", "&7This change is cosmetic."), new ItemStack(Material.FIREWORK_CHARGE), 5000, CosmeticRarity.COMMON, "pictures/nightfall.png"), new SprayCosmetic(6, "Cloudy Sky", Arrays.asList("&7Select the Cloudy Sky Spray.", "&7This change is cosmetic."), (new ItemBuilder(Material.INK_SACK)).setData(15).build(), 5000, CosmeticRarity.COMMON, "pictures/cloudy_sky.png"), new SprayCosmetic(7, "Mountains", Arrays.asList("&7Select the Mountains Spray.", "&7This change is cosmetic."), new ItemStack(Material.SULPHUR), 5000, CosmeticRarity.COMMON, "pictures/mountains.png"), new SprayCosmetic(8, "Magic Spells", Arrays.asList("&7Select the Magic Spells", "&7Spray. This change is", "&7cosmetic."), new ItemStack(Material.RED_MUSHROOM), 5000, CosmeticRarity.COMMON, "pictures/magic_spells.png"), new SprayCosmetic(9, "Fall", Arrays.asList("&7Select the Fall Spray.", "&7This change is cosmetic."), new ItemStack(Material.BUCKET), 5000, CosmeticRarity.COMMON, "pictures/fall.png"), new SprayCosmetic(10, "Way Out", Arrays.asList("&7Select the Way Out.", "&7This change is cosmetic."), new ItemStack(Material.HAY_BLOCK), 5000, CosmeticRarity.COMMON, "pictures/way_out.png"), new SprayCosmetic(30, "Dessin Paysage", Arrays.asList("&7Select the Dessin Paysage.", "&7This change is cosmetic."), (new ItemBuilder(Material.DOUBLE_PLANT)).setData(4).build(), 10000, CosmeticRarity.RARE, "pictures/dessin_paysage.png"), new SprayCosmetic(31, "Lighthouse", Arrays.asList("&7Select the Lighthouse.", "&7This change is cosmetic."), new ItemStack(Material.BEACON), 10000, CosmeticRarity.RARE, "pictures/lighthouse.png"), new SprayCosmetic(32, "Night", Arrays.asList("&7Select the Night.", "&7This change is cosmetic."), SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDA3MTU0OTFiZjJiODVjMjc2ZmZiNzAxN2JhY2I0NDNjNzg5YjBlNWQ0NjVmYzMzYjVmOTkzYmQzYjQyMGZiZCJ9fX0="), 10000, CosmeticRarity.RARE, "pictures/night.png"), new SprayCosmetic(33, "Promise", Arrays.asList("&7Select the Promise.", "&7This change is cosmetic."), SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHBzOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlL2E4NjQ1MDVkNDVlZjQ4YzU3YTUzZjNkZmVhNzcwZDQ0ZjExMmU0NmJhYTVhNWQ5MzI0ZDJiYjRkYjg4In19fQ=="), 10000, CosmeticRarity.RARE, "pictures/promise.png"), new SprayCosmetic(34, "Grassland", Arrays.asList("&7Select the Grassland.", "&7This change is cosmetic."), new ItemStack(Material.GRASS), 10000, CosmeticRarity.RARE, "pictures/grassland.png"), new SprayCosmetic(35, "Tower", Arrays.asList("&7Select the Tower.", "&7This change is cosmetic."), SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZWM5YzEwOWYxOWE3MDUzMTExMWY5Zjc1MzMxZTZkZDMwMGMzNjc1MTI0YWI4YjAzMTYwOWEwYmY3NzAxNThjYiJ9fX0="), 10000, CosmeticRarity.RARE, "pictures/tower.png"), new SprayCosmetic(36, "Under The Wetlands", Arrays.asList("&7Select the Under The", "&7Wetlands. This change", "&7is cosmetic."), (new ItemBuilder(Material.DOUBLE_PLANT)).setData(3).build(), 10000, CosmeticRarity.RARE, "pictures/under_the_wetlands.png"), new SprayCosmetic(37, "Beach", Arrays.asList("&7Select the Beach.", "&7This change is cosmetic."), SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOWIyNTEzYzhkMDhjNjBhZDM3ODVkM2E5YTY1MWI3MzI5YzVmMjY5MzdhY2EyZmM4ZGZhZjM0NDFjOWJkOWRhMiJ9fX0="), 10000, CosmeticRarity.RARE, "pictures/beach.png"), new SprayCosmetic(38, "Overview", Arrays.asList("&7Select the Overview.", "&7This change is cosmetic."), new ItemStack(Material.PAINTING), 10000, CosmeticRarity.RARE, "pictures/overview.png"), new SprayCosmetic(39, "Japanese Castle", Arrays.asList("&7Select the Japanese Castle.", "&7This change is cosmetic."), SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTQyZmFmYzhmYmRjZmVlZjhjYzkzNTExZjRlYjIxZTg0MjlhY2I5MmVmZjE1ZGRlYmZhYmMzMDBiNTBhN2JmNSJ9fX0="), 10000, CosmeticRarity.RARE, "pictures/japanese_castle.png"), new SprayCosmetic(60, "Path of Angel", Arrays.asList("&7Select the Path of Angel.", "&7This change is cosmetic."), SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTVjOGEyYzA3ODNlOTY1NzE4NmFkYmFkYTk5OTBhY2U1MGU0ZGQyYWY1MWIzYzJkY2U1Mzg4NGVmZjY2MyJ9fX0="), 25000, CosmeticRarity.EPIC, "pictures/path_of_angel.png"), new SprayCosmetic(61, "Far Away", Arrays.asList("&7Select the Far Away.", "&7This change is cosmetic."), SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODliYzQ4MmFhZjU1MzZjN2VmZWE3ODUxZTM2Yzg1Y2YyY2VkYWU1NWFmY2YwZTA3NjFlZjI2MTk1NmRiYjAifX19"), 25000, CosmeticRarity.EPIC, "pictures/far_away.png"), new SprayCosmetic(62, "Witch", Arrays.asList("&7Select the Witch.", "&7This change is cosmetic."), SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDk0MmI1YTllY2IwYTRiODFmYTQ2ZGJjNDZkMjYwMzNjNDAxYjhiYTVlZWQ3ZGIzMzdlMTYxNmNlMWQ2NWQzZiJ9fX0="), 25000, CosmeticRarity.EPIC, "pictures/witch.png"), new SprayCosmetic(90, "Castle", Arrays.asList("&7Select the Castle.", "&7This change is cosmetic."), SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzE3MmQwYTBkNjk2OTIxNmI3ZjBiMmY5OWFkYjQwOTk0NWM1ZGU5YjA4MzFmZjVlZjA2NGJhNWYzODM1ZTY5NiJ9fX0="), 100000, CosmeticRarity.LEGENDARY, "pictures/castle.png"), new SprayCosmetic(91, "Mystical Mushroom", Arrays.asList("&7Select the Mystical Mushroom.", "&7This change is cosmetic."), SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTI4ZTQ3ODA3ZWFlMzAyODExZjlmNGZmM2U3ZjM2ZTJmNWM1NDI4NmRiZWI2ZGVmNTAyNzBhOWJmZTdjODk3ZSJ9fX0="), 100000, CosmeticRarity.LEGENDARY, "pictures/mystical_mushroom.png"), new SprayCosmetic(92, "Golden Tree", Arrays.asList("&7Select the Golden Tree.", "&7This change is cosmetic."), SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMWFlNTMyY2ZiNWFhNjhlOGE3MDQwYjY5MTczZTFmN2JjMGRkNGE0NzFkNzNkYTk1MWVhNjg1YmRiZTRkNGVlNiJ9fX0="), 100000, CosmeticRarity.LEGENDARY, "pictures/golden_tree.png"), new SprayCosmetic(93, "Jellyfish Princess", Arrays.asList("&7Select the Jellyfish Princess.", "&7This change is cosmetic."), SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjNkZTQ4YTg0NjY4YTM2MTkxODdkYTE5NmU3NzdmOTMxZjc1NTQ4NDllOGYyNDM4OTdhYzgzYzhhZDYxIn19fQ=="), 100000, CosmeticRarity.LEGENDARY, "pictures/jellyfish_princess.png")).forEach(SprayCosmetic::register);
        Cosmetics.getLog().info("Sprays has been loaded.");
    }

    private static void loadDeathCries() {
        Cosmetics.getLog().info("Starting to load Death Cries.");
        Arrays.asList(new BazingaSound(), new DeflatedToySound(), new EndermanSound(), new DinosaurSound(), new RobotMouseSound(), new PigSound(), new GrumpyVillagerSound(), new SadPuppySound(), new MonsterBurpSound(), new FireballSound(), new DryBonesSound(), new DingSound(), new SplashSound(), new BatSound(), new PlopSound(), new GoneSound(), new BurpSound(), new ScurrySound(), new SquealSound(), new DousedLanternSound(), new AwwSound(), new EnergySound(), new GrumbleSound(), new HowlSound(), new SniffSound(), new SqueakSound(), new FireworkSound(), new DragonRoarSound(), new SadMooSound(), new ArcadeSound(), new MiracleSound(), new RageSound()).forEach(DeathCryEffect::register);
        Cosmetics.getLog().info("Death Cries has been loaded.");
    }

    private static void loadShopkeeperSkins() {
        Cosmetics.getLog().info("Starting to load Shopkeeper Skins.");
        Arrays.asList(new ShopkeeperEntity("Blacksmith", Arrays.asList("&7Select Blacksmith as your", "&7Shopkeeper!"), new ItemStack(Material.MONSTER_EGG, 1, (short)120), 0, CosmeticRarity.COMMON, -1, EntityType.VILLAGER), new ShopkeeperEntity("Skeleton", Arrays.asList("&7Select Skeleton as your", "&7Shopkeeper!"), new ItemStack(Material.MONSTER_EGG, 1, (short)51), 5000, CosmeticRarity.COMMON, 1, EntityType.SKELETON), new ShopkeeperEntity("Zombie Pigman", Arrays.asList("&7Select Zombie Pigman as your", "&7Shopkeeper!"), new ItemStack(Material.MONSTER_EGG, 1, (short)57), 5000, CosmeticRarity.COMMON, 2, EntityType.PIG_ZOMBIE), new ShopkeeperEntity("Zombie", Arrays.asList("&7Select Zombie as your", "&7Shopkeeper!"), new ItemStack(Material.MONSTER_EGG, 1, (short)54), 5000, CosmeticRarity.COMMON, 3, EntityType.ZOMBIE), new ShopkeeperEntity("Villager Zombie", Arrays.asList("&7Select Villager Zombie as your", "&7Shopkeeper!"), new ItemStack(Material.MONSTER_EGG, 1, (short)54), 5000, CosmeticRarity.COMMON, 4, EntityType.ZOMBIE), new ShopkeeperEntity("Blaze", Collections.singletonList("&7Select Blaze as your Shopkeeper!"), new ItemStack(Material.MONSTER_EGG, 1, (short)61), 5000, CosmeticRarity.COMMON, 6, EntityType.BLAZE), new ShopkeeperPlayer("Bed Salesman", Arrays.asList("&7Select Bed Salesman as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String) NPCData.BED_SALESMAN.get(2)), 5000, CosmeticRarity.COMMON, 7, new SkinInformation(NPCData.BED_SALESMAN)), new ShopkeeperPlayer("Holiday Bartender", Arrays.asList("&7Select Holiday Bartender as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.HOLIDAY_BARTENDER.get(2)), 5000, CosmeticRarity.COMMON, 8, new SkinInformation(NPCData.HOLIDAY_BARTENDER)), new ShopkeeperPlayer("Magic Vendor", Arrays.asList("&7Select Magic Vendor as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.MAGIC_VENDOR.get(2)), 5000, CosmeticRarity.COMMON, 9, new SkinInformation(NPCData.MAGIC_VENDOR)), new ShopkeeperPlayer("Chen", Collections.singletonList("&7Select Chen as your Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.CHEN.get(2)), 15000, CosmeticRarity.COMMON, 10, new SkinInformation(NPCData.CHEN)), new ShopkeeperPlayer("Li", Collections.singletonList("&7Select Li as your Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.LI.get(2)), 15000, CosmeticRarity.COMMON, 11, new SkinInformation(NPCData.LI)), new ShopkeeperPlayer("Xiu", Collections.singletonList("&7Select Xiu as your Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.XIU.get(2)), 15000, CosmeticRarity.COMMON, 12, new SkinInformation(NPCData.XIU)), new ShopkeeperPlayer("Zhao", Collections.singletonList("&7Select Zhao as your Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.ZHAO.get(2)), 15000, CosmeticRarity.COMMON, 13, new SkinInformation(NPCData.ZHAO)), new ShopkeeperPlayer("Stellar", Arrays.asList("&7Select Stellar as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.STELLAR.get(2)), 15000, CosmeticRarity.COMMON, 14, new SkinInformation(NPCData.STELLAR)), new ShopkeeperEntity("Creeper", Arrays.asList("&7Select Creeper as your", "&7Shopkeeper!"), new ItemStack(Material.MONSTER_EGG, 1, (short)50), 10000, CosmeticRarity.RARE, 15, EntityType.CREEPER), new ShopkeeperEntity("Witch", Collections.singletonList("&7Select Witch as your Shopkeeper!"), new ItemStack(Material.MONSTER_EGG, 1, (short)66), 10000, CosmeticRarity.RARE, 16, EntityType.WITCH), new ShopkeeperPlayer("Bed Researcher", Arrays.asList("&7Select Bed Researcher as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.BED_RESEARCHER.get(2)), 10000, CosmeticRarity.RARE, 17, new SkinInformation(NPCData.BED_RESEARCHER)), new ShopkeeperPlayer("King Of Beds", Arrays.asList("&7Select King Of Beds as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.KING_OF_BEDS.get(2)), 10000, CosmeticRarity.RARE, 18, new SkinInformation(NPCData.KING_OF_BEDS)), new ShopkeeperEntity("Snowman", Arrays.asList("&7Select Snowman as your", "&7Shopkeeper!"), new ItemStack(Material.MONSTER_EGG, 1, (short)97), 10000, CosmeticRarity.RARE, 19, EntityType.SNOWMAN), new ShopkeeperPlayer("Bao", Collections.singletonList("&7Select Bao as your Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.BAO.get(2)), 30000, CosmeticRarity.RARE, 20, new SkinInformation(NPCData.BAO)), new ShopkeeperPlayer("Wei", Collections.singletonList("&7Select Wei as your Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.WEI.get(2)), 30000, CosmeticRarity.RARE, 21, new SkinInformation(NPCData.WEI)), new ShopkeeperPlayer("Egg Delivery", Arrays.asList("&7Select Egg Delivery as your", "&7Shopkeeper"), SkullUtil.makeTextureSkull((String)NPCData.EGG_DELIVERY.get(2)), 30000, CosmeticRarity.RARE, 22, new SkinInformation(NPCData.EGG_DELIVERY)), new ShopkeeperPlayer("Killer", Arrays.asList("&7Select Killer as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.KILLER.get(2)), 30000, CosmeticRarity.RARE, 23, new SkinInformation(NPCData.KILLER)), new ShopkeeperPlayer("Cheesy", Arrays.asList("&7Select Cheesy as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.CHEESY.get(2)), 30000, CosmeticRarity.RARE, 24, new SkinInformation(NPCData.CHEESY)), new ShopkeeperPlayer("Bunny Costume", Arrays.asList("&7Select Bunny Costume as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.BUNNY_COSTUME.get(2)), 30000, CosmeticRarity.RARE, 25, new SkinInformation(NPCData.BUNNY_COSTUME)), new ShopkeeperPlayer("Present Man", Arrays.asList("&7Select Present Man as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.PRESENT_MAN.get(2)), 30000, CosmeticRarity.RARE, 26, new SkinInformation(NPCData.PRESENT_MAN)), new ShopkeeperPlayer("Blue Sheep Pajamas", Arrays.asList("&7Select Blue Sheep Pajamas as", "&7your Shopkeeper!"), new ItemStack(Material.INK_SACK, 1, (short)4), 30000, CosmeticRarity.RARE, 27, new SkinInformation(NPCData.BLUE_SHEEP_PAJAMAS)), new ShopkeeperPlayer("Purple Pig Pajamas", Arrays.asList("&7Select Purple Pig Pajamas as", "&7your Shopkeeper!"), new ItemStack(Material.INK_SACK, 1, (short)5), 30000, CosmeticRarity.RARE, 28, new SkinInformation(NPCData.PURPLE_PIG_PAJAMAS)), new ShopkeeperPlayer("Red Frog Pajamas", Arrays.asList("&7Select Red Frog Pajamas as your", "&7Shopkeeper!"), new ItemStack(Material.INK_SACK, 1, (short)1), 30000, CosmeticRarity.RARE, 29, new SkinInformation(NPCData.RED_FROG_PAJAMAS)), new ShopkeeperPlayer("Green Cow Pajamas", Arrays.asList("&7Select Green Cow Pajamas as your", "&7Shopkeeper!"), new ItemStack(Material.INK_SACK, 1, (short)2), 30000, CosmeticRarity.RARE, 30, new SkinInformation(NPCData.GREEN_COW_PAJAMAS)), new ShopkeeperPlayer("Evil Eye", Arrays.asList("&7Select Evil Eye as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.EVIL_EYE.get(2)), 25000, CosmeticRarity.EPIC, 31, new SkinInformation(NPCData.EVIL_EYE)), new ShopkeeperPlayer("Ender Pulse", Arrays.asList("&7Select Ender Pulse as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.ENDER_PULSE.get(2)), 25000, CosmeticRarity.EPIC, 32, new SkinInformation(NPCData.ENDER_PULSE)), new ShopkeeperPlayer("Santa", Collections.singletonList("&7Select Santa as your Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.SANTA.get(2)), 25000, CosmeticRarity.EPIC, 33, new SkinInformation(NPCData.SANTA)), new ShopkeeperPlayer("Holiday Tree", Arrays.asList("&7Select Holiday Tree as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.HOLIDAY_TREE.get(2)), 25000, CosmeticRarity.EPIC, 34, new SkinInformation(NPCData.HOLIDAY_TREE)), new ShopkeeperPlayer("Lucky Cat", Arrays.asList("&7Select Lucky Cat as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.LUCKY_CAT.get(2)), 75000, CosmeticRarity.EPIC, 35, new SkinInformation(NPCData.LUCKY_CAT)), new ShopkeeperPlayer("Cute Puppy", Arrays.asList("&7Select Cute Puppy as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.CUTE_PUPPY.get(2)), 75000, CosmeticRarity.EPIC, 36, new SkinInformation(NPCData.CUTE_PUPPY)), new ShopkeeperEntity("Enderman", Arrays.asList("&7Select Enderman as your", "&7Shopkeeper!"), new ItemStack(Material.MONSTER_EGG, 1, (short)58), 75000, CosmeticRarity.EPIC, 37, EntityType.ENDERMAN), new ShopkeeperPlayer("Mr. Giftman", Arrays.asList("&7Select Mr. Giftman as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.MR_GIFTMAN.get(2)), 75000, CosmeticRarity.EPIC, 38, new SkinInformation(NPCData.MR_GIFTMAN)), new ShopkeeperPlayer("Mouse", Collections.singletonList("&7Select Mouse as your Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.MOUSE.get(2)), 75000, CosmeticRarity.EPIC, 39, new SkinInformation(NPCData.MOUSE)), new ShopkeeperPlayer("Bunny in a Suit", Arrays.asList("&7Select Bunny in a Suit as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.BUNNY_IN_A_SUIT.get(2)), 75000, CosmeticRarity.EPIC, 40, new SkinInformation(NPCData.BUNNY_IN_A_SUIT)), new ShopkeeperPlayer("Skeletor", Arrays.asList("&7Select Skeletor as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.SKELETOR.get(2)), 75000, CosmeticRarity.EPIC, 41, new SkinInformation(NPCData.SKELETOR)), new ShopkeeperPlayer("Watcher", Arrays.asList("&7Select Watcher as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.WATCHER.get(2)), 75000, CosmeticRarity.EPIC, 42, new SkinInformation(NPCData.WATCHER)), new ShopkeeperPlayer("Penguin", Arrays.asList("&7Select Penguin as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.PENGUIN.get(2)), 75000, CosmeticRarity.EPIC, 44, new SkinInformation(NPCData.PENGUIN)), new ShopkeeperPlayer("Aqua Duck Pajamas", Arrays.asList("&7Select Aqua Duck Pajamas as your", "&7Shopkeeper!"), new ItemStack(Material.INK_SACK, 1, (short)6), 75000, CosmeticRarity.EPIC, 45, new SkinInformation(NPCData.AQUA_DUCK_PAJAMAS)), new ShopkeeperPlayer("Pink Bunny Pajamas", Arrays.asList("&7Select Pink Bunny Pajamas as", "&7your Shopkeeper!"), new ItemStack(Material.INK_SACK, 1, (short)9), 75000, CosmeticRarity.EPIC, 46, new SkinInformation(NPCData.PINK_BUNNY_PAJAMAS)), new ShopkeeperPlayer("Pink Rabbit", Arrays.asList("&7Select Pink Rabbit as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.PINK_RABBIT.get(2)), 75000, CosmeticRarity.EPIC, 47, new SkinInformation(NPCData.PINK_RABBIT)), new ShopkeeperPlayer("Blue Rabbit", Arrays.asList("&7Select Blue Rabbit as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.BLUE_RABBIT.get(2)), 75000, CosmeticRarity.EPIC, 48, new SkinInformation(NPCData.BLUE_RABBIT)), new ShopkeeperPlayer("Astronaut", Arrays.asList("&7Select Astronaut as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.ASTRONAUT.get(2)), 100000, CosmeticRarity.LEGENDARY, 49, new SkinInformation(NPCData.ASTRONAUT)), new ShopkeeperPlayer("Toonywise", Arrays.asList("&7Select Toonywise as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.TOONYWISE.get(2)), 100000, CosmeticRarity.LEGENDARY, 50, new SkinInformation(NPCData.TOONYWISE)), new ShopkeeperPlayerSkin("You!", Arrays.asList("&7Select yourself as you own", "&7Shopkeeper! Your own skin will", "&7be displayed."), SkullUtil.makeTextureSkull("eyJ0aW1lc3RhbXAiOjE1MTAyNjY3MTI0NTEsInByb2ZpbGVJZCI6IjQxZDNhYmMyZDc0OTQwMGM5MDkwZDU0MzRkMDM4MzFiIiwicHJvZmlsZU5hbWUiOiJNZWdha2xvb24iLCJzaWduYXR1cmVSZXF1aXJlZCI6dHJ1ZSwidGV4dHVyZXMiOnsiU0tJTiI6eyJ1cmwiOiJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlL2Q0YTE1NjM4NjlkOTJhNmI3MWUzYWJmZjhlOGNhYjIxZGNmYWQ3OGMzOWVkMWZhZDUxMmYyMTZlYWU3YWQifX19"), 300000, CosmeticRarity.LEGENDARY, 51), new ShopkeeperPlayer("Quack", Collections.singletonList("&7Select Quack as your Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.QUACK.get(2)), 100000, CosmeticRarity.LEGENDARY, 52, new SkinInformation(NPCData.QUACK)), new ShopkeeperPlayer("Reindeer", Arrays.asList("&7Select Reindeer as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.REINDEER.get(2)), 100000, CosmeticRarity.LEGENDARY, 54, new SkinInformation(NPCData.REINDEER)), new ShopkeeperPlayer("Dragon", Arrays.asList("&7Select Dragon as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.DRAGON.get(2)), 300000, CosmeticRarity.LEGENDARY, 56, new SkinInformation(NPCData.DRAGON)), new ShopkeeperPlayer("Scared Cattle", Arrays.asList("&7Select Scared Cattle as your", "&7Shopkeeper!"), SkullUtil.makeTextureSkull((String)NPCData.SCARED_CATTLE.get(2)), 100000, CosmeticRarity.LEGENDARY, 57, new SkinInformation(NPCData.SCARED_CATTLE))).forEach(ShopkeeperSkinCosmetic::register);
        Cosmetics.getLog().info("Shopkeeper Skins has been loaded.");
    }

    private static void loadKillMessages() {
        Cosmetics.getLog().info("Starting to load Kill Messages.");
        Arrays.asList(new FireMessage(), new WesternMessage(), new HonourableMessage(), new LoveMessage(), new BbqMessage(), new WoofWoofMessage(), new SantaWorkshopMessage(), new PrimalMessage(), new OinkMessage(), new SqueakMessage(), new BuzzMessage(), new OxdMessage(), new PirateMessage(), new LiterallySpookyMessage(), new MemedMessage(), new DramaticMessage(), new NobleMessage(), new SnowStormMessage(), new EggyMessage(), new CelebratoryMessage(), new WrappedUpMessage(), new ToTheMoonMessage(), new TriumphMessage(), new GloriousMessage()).forEach(KillMessageCosmetic::register);
        Cosmetics.getLog().info("Kill Messages has been loaded.");
    }

    private static void loadBedDestroyEffect() {
        Cosmetics.getLog().info("Starting to load Bed Destroy Effects.");
        Arrays.asList(new dev.necro.cosmetics.cosmetics.bedDestroyEffects.SquidMissileEffect(), new dev.necro.cosmetics.cosmetics.bedDestroyEffects.FireworksEffect(), new LightningEffect(), new GhostEffect(), new LavaExplosionEffect(), new PigMissileEffect(), new dev.necro.cosmetics.cosmetics.bedDestroyEffects.TornadoEffect(), new ThiefEffect(), new PumpkinExplosionEffect(), new PresentEffect(), new EggsplosionEffect(), new BlizzardEffect(), new BedBugsEffect(), new PigsplosionEffect(), new FishyEffect(), new LadyBugEffect()).forEach(BedDestroyCosmetic::register);
        Cosmetics.getLog().info("Bed Destroy Effects has been loaded.");
    }
}
 
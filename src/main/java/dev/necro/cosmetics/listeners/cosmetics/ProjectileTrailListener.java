package dev.necro.cosmetics.listeners.cosmetics;

import java.util.List;
import java.util.Random;

import dev.necro.cosmetics.api.cosmetics.CosmeticType;
import dev.necro.cosmetics.api.cosmetics.projectileTrails.ProjectileTrailCosmetic;
import dev.necro.cosmetics.api.database.PlayerData;
import dev.necro.cosmetics.Cosmetics;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Egg;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;

public class ProjectileTrailListener implements Listener {
    private final Random r = new Random();

    @EventHandler
    public void onProjectileLaunch(ProjectileLaunchEvent e) {
        if (!e.isCancelled()) {
            if (e.getEntity().getShooter() instanceof Player) {
                if (!e.getEntity().isDead()) {
                    if (!(e.getEntity() instanceof Egg)) {
                        if (e.getEntity() instanceof Arrow) {
                            ((Arrow)e.getEntity()).setCritical(false);
                        }

                        Player p = (Player)e.getEntity().getShooter();
                        PlayerData pd = Cosmetics.getPlayerData(p);
                        int id = pd.getSelectedCosmetic(CosmeticType.PROJECTILE_TRAIL);
                        if (id != -1) {
                            ProjectileTrailCosmetic c;
                            if (id == 0) {
                                List<Integer> owned = pd.getOwnedCosmetics(CosmeticType.PROJECTILE_TRAIL);
                                if (owned.isEmpty()) {
                                    c = ProjectileTrailCosmetic.getById(-1);
                                } else {
                                    c = ProjectileTrailCosmetic.getById(this.r.nextInt(owned.size()));
                                }
                            } else {
                                c = ProjectileTrailCosmetic.getById(id);
                            }

                            if (c.isCustom()) {
                                c.play(e.getEntity());
                            } else {
                                Cosmetics.getProjectileHandler().add(e.getEntity(), c);
                            }

                        }
                    }
                }
            }
        }
    }

    @EventHandler
    public void onProjectileHit(ProjectileHitEvent e) {
        if (!e.getEntity().isDead()) {
            if (e.getEntity().getPassenger() != null) {
                e.getEntity().getPassenger().remove();
            }

            if (e.getEntity().hasMetadata("CosmeticsProjectile")) {
                e.getEntity().remove();
            } else {
                Cosmetics.getProjectileHandler().remove(e.getEntity());
            }

        }
    }

    @EventHandler
    public void onDamage(EntityDamageByEntityEvent e) {
        if (e.getEntity().hasMetadata("CosmeticsProjectileEntity")) {
            e.setCancelled(true);
        }

    }
}
 
/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Arrow
 *  org.bukkit.entity.Egg
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.entity.EntityDamageByEntityEvent
 *  org.bukkit.event.entity.ProjectileHitEvent
 *  org.bukkit.event.entity.ProjectileLaunchEvent
 */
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

public class ProjectileTrailListener
implements Listener {
    private final Random r = new Random();

    @EventHandler
    public void onProjectileLaunch(ProjectileLaunchEvent e) {
        List<Integer> owned;
        Player p;
        PlayerData pd;
        int id;
        if (e.isCancelled()) {
            return;
        }
        if (!(e.getEntity().getShooter() instanceof Player)) {
            return;
        }
        if (e.getEntity().isDead()) {
            return;
        }
        if (e.getEntity() instanceof Egg) {
            return;
        }
        if (e.getEntity() instanceof Arrow) {
            ((Arrow)e.getEntity()).setCritical(false);
        }
        if ((id = (pd = Cosmetics.getPlayerData(p = (Player)e.getEntity().getShooter())).getSelectedCosmetic(CosmeticType.PROJECTILE_TRAIL)) == -1) {
            return;
        }
        ProjectileTrailCosmetic c = id == 0 ? ((owned = pd.getOwnedCosmetics(CosmeticType.PROJECTILE_TRAIL)).isEmpty() ? ProjectileTrailCosmetic.getById(-1) : ProjectileTrailCosmetic.getById(this.r.nextInt(owned.size()))) : ProjectileTrailCosmetic.getById(id);
        if (c.isCustom()) {
            c.play(e.getEntity());
        } else {
            Cosmetics.getProjectileHandler().add(e.getEntity(), c);
        }
    }

    @EventHandler
    public void onProjectileHit(ProjectileHitEvent e) {
        if (e.getEntity().isDead()) {
            return;
        }
        if (e.getEntity().getPassenger() != null) {
            e.getEntity().getPassenger().remove();
        }
        if (e.getEntity().hasMetadata("CosmeticsProjectile")) {
            e.getEntity().remove();
        } else {
            Cosmetics.getProjectileHandler().remove(e.getEntity());
        }
    }

    @EventHandler
    public void onDamage(EntityDamageByEntityEvent e) {
        if (e.getEntity().hasMetadata("CosmeticsProjectileEntity")) {
            e.setCancelled(true);
        }
    }
}


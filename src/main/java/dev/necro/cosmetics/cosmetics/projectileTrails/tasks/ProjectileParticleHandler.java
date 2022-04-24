package dev.necro.cosmetics.cosmetics.projectileTrails.tasks;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import dev.necro.cosmetics.api.cosmetics.projectileTrails.ProjectileTrailCosmetic;
import org.bukkit.entity.Projectile;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class ProjectileParticleHandler extends BukkitRunnable {
    private final LinkedHashMap<Projectile, ProjectileTrailCosmetic> projectilesMap = new LinkedHashMap();
    private final List<Projectile> toRemove = new ArrayList();

    public void run() {
        if (!this.projectilesMap.isEmpty()) {
            this.projectilesMap.forEach((p, c) -> {
                if (!p.isDead() && !p.doesBounce()) {
                    c.play(p);
                } else {
                    this.toRemove.add(p);
                }

            });
            List var10000 = this.toRemove;
            LinkedHashMap var10001 = this.projectilesMap;
            Objects.requireNonNull(var10001);
            var10000.forEach(var10001::remove);
            this.toRemove.clear();
        }
    }

    public void add(Projectile p, ProjectileTrailCosmetic c) {
        this.projectilesMap.put(p, c);
    }

    public void remove(Projectile p) {
        this.projectilesMap.remove(p);
    }

    public void start(Plugin p) {
        this.runTaskTimer(p, 0L, 1L);
    }
}
 


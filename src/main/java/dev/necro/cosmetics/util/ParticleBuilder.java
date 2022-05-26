package dev.necro.cosmetics.util;

import net.minecraft.server.v1_8_R3.EnumParticle;
import net.minecraft.server.v1_8_R3.Packet;
import net.minecraft.server.v1_8_R3.PacketPlayOutWorldParticles;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;

public class ParticleBuilder {
    Location location;
    EnumParticle particle;
    float offsetX;
    float offsetY;
    float offsetZ;
    float velocity;
    int count;
    
    public ParticleBuilder(final Location location, final EnumParticle particle) {
        this.location = location;
        this.particle = particle;
        this.offsetX = 0.0f;
        this.offsetY = 0.0f;
        this.offsetZ = 0.0f;
        this.velocity = 0.0f;
        this.count = 1;
    }
    
    public void play() {
        final PacketPlayOutWorldParticles pwp = new PacketPlayOutWorldParticles(this.particle, true, (float)this.location.getX(), (float)this.location.getY(), (float)this.location.getZ(), this.offsetX, this.offsetY, this.offsetZ, this.velocity, this.count, new int[0]);
        Bukkit.getOnlinePlayers().forEach(p -> p.getHandle().playerConnection.sendPacket(pwp));
    }
    
    public ParticleBuilder setOffsetX(final float offsetX) {
        this.offsetX = offsetX;
        return this;
    }
    
    public ParticleBuilder setOffsetY(final float offsetY) {
        this.offsetY = offsetY;
        return this;
    }
    
    public ParticleBuilder setOffsetZ(final float offsetZ) {
        this.offsetZ = offsetZ;
        return this;
    }
    
    public ParticleBuilder setVelocity(final float velocity) {
        this.velocity = velocity;
        return this;
    }
    
    public ParticleBuilder setCount(final int count) {
        this.count = count;
        return this;
    }
    
    public static void playColored(final Location loc, final Color color, final EnumParticle ep) {
        final PacketPlayOutWorldParticles p2 = new PacketPlayOutWorldParticles(ep, true, (float)loc.getX(), (float)loc.getY(), (float)loc.getZ(), color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, 1.0f, 0, new int[0]);
        Bukkit.getOnlinePlayers().forEach(p -> p.getHandle().playerConnection.sendPacket(p2));
    }
    
    public static void playColoredDust(final Location loc, final Color color) {
        playColored(loc, color, EnumParticle.REDSTONE);
    }
    
    public static void playColoredSpell(final Location loc, final Color color) {
        playColored(loc, color, EnumParticle.SPELL_MOB);
    }
}


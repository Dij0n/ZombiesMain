package dijon.zombiesMain.Shooter;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.block.Block;
import org.bukkit.entity.BlockDisplay;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.util.Vector;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Raycast {

    public enum TargetType{
        BLOCK,
        ENTITY,
        AIR
    }

    //These are Initialized
    Location initialLoc;
    Player p;
    double maxDist;
    double dist = 0;
    double interval;
    Particle particle;
    Particle.DustOptions dust;
    Vector bloomifiedVector;


    //These are found using the Raycast() method
    TargetType target;
    Location finalLoc;
    Block blockFound = null;
    Set<Entity> entities = new HashSet<>();

    public Raycast(Player p, double maxDist) {
        this.p = p;
        this.initialLoc = p.getEyeLocation();
        this.maxDist = maxDist;

        raycast(false);
    }

    public Raycast(Player p, double maxDist, double interval, double bloomAngle, boolean bloomEnabled, Particle particle, Particle.DustOptions dust) {
        this.p = p;
        this.initialLoc = p.getEyeLocation();
        this.maxDist = maxDist;
        this.particle = particle;
        this.dust = dust;
        this.interval = interval;


        if(bloomEnabled){
            bloomifiedVector = randomBloomModifier(p.getEyeLocation().getDirection(), bloomAngle);
        }else{
            bloomifiedVector = p.getEyeLocation().getDirection();
        }

        bloomifiedVector.multiply(0.5);

        raycast(true);
    }

    private void moveForward(){
        initialLoc.add(bloomifiedVector);
    }
    private boolean blockCheck(){
        return p.getWorld().getBlockAt(initialLoc).getType() != Material.AIR && p.getWorld().getBlockAt(initialLoc).getType() != Material.LIGHT;
    }
    private boolean entityCheck(){
        entities.clear();

        Collection<Entity> livingEntities = p.getWorld().getNearbyEntities(initialLoc, 0.2, 0.2, 0.2);
        livingEntities.removeIf(e -> !((e instanceof LivingEntity)));
        livingEntities.remove(p);

        entities.addAll(livingEntities);

        return !entities.isEmpty();
    }

    private void raycast(boolean intervalEnabled){
        dist += 0.5;

        if(dist % interval == 0 && intervalEnabled && dist > 2){
            initialLoc.getWorld().spawnParticle(particle, initialLoc, 5, 0, 0, 0, 0, dust, true);
        }

        if(!(blockCheck() || entityCheck())){
            if(dist >= maxDist){
                target = TargetType.AIR;
                finalLoc = initialLoc;
                return;
            }
            moveForward();
            raycast(intervalEnabled);
        }else{
            if(blockCheck()){
                blockFound = p.getWorld().getBlockAt(initialLoc);
                target = TargetType.BLOCK;
            }
            if(entityCheck()){
                target = TargetType.ENTITY; //Entities have a higher priority, and so are checked last
            }
            finalLoc = initialLoc;
        }
    }

    public Vector randomBloomModifier(Vector eyeVector, double bloomAngle){

        Vector newEyeVector = eyeVector.clone();

        Vector xAxis = eyeVector.rotateAroundY(90);
        xAxis.setY(0);
        Vector yAxis = new Vector(0, 1, 0);

        newEyeVector.rotateAroundAxis(yAxis, generateRandomRotation(bloomAngle));
        newEyeVector.rotateAroundAxis(xAxis, generateRandomRotation(bloomAngle));

        newEyeVector.normalize();

        return newEyeVector;
    }

    public double generateRandomRotation(double range){
        double modifier = Math.random();
        modifier *= range * 2;
        modifier -= range;
        return modifier;
    }


    //INFORMATION OBTAINED FROM THE RAYCAST

    public TargetType getTarget() {
        return target;
    }
    public Location getFinalLoc() {
        return finalLoc;
    }
    public Block getBlockFound() {
        return blockFound;
    }
    public Collection<Entity> getEntities() {
        if(entities.isEmpty()) return null;
        return entities;
    }
    public Entity getEntity() {
        if(entities.isEmpty()) return null;
        return entities.iterator().next();
    }

    public boolean isHeadshot(){
        Entity victim = getEntity();
        if (victim == null) return false;
        double distToHead= victim.getLocation().distance(finalLoc);

        return (distToHead >= 1.64D);
    }
}

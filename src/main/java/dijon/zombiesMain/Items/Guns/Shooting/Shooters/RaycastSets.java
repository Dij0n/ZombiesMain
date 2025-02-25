package dijon.zombiesMain.Items.Guns.Shooting.Shooters;

import org.bukkit.Material;
import org.bukkit.Tag;
import org.bukkit.block.*;
import org.bukkit.block.data.type.Fence;
import org.bukkit.block.data.type.Gate;
import org.bukkit.block.data.type.Slab;
import org.bukkit.block.data.type.TrapDoor;
import org.bukkit.material.PressureSensor;

import javax.swing.*;
import java.util.HashSet;
import java.util.Set;

public class RaycastSets {

    public static final Set<Material> rayCastIgnored = new HashSet<>();
    public static final Set<BlockState> rayCastStatesIgnored = new HashSet<>();

    public static void initialize(){
        rayCastIgnored.add(Material.SHORT_GRASS);
        rayCastIgnored.add(Material.TALL_GRASS);
        rayCastIgnored.add(Material.LIGHT);
        rayCastIgnored.add(Material.AIR);

        rayCastIgnored.add(Material.BARRIER);
        rayCastIgnored.add(Material.IRON_BARS);
        rayCastIgnored.add(Material.COPPER_GRATE);

        rayCastIgnored.add(Material.DEAD_BUSH);
        rayCastIgnored.add(Material.LANTERN);
        rayCastIgnored.add(Material.SOUL_LANTERN);
        rayCastIgnored.add(Material.CHAIN);
        rayCastIgnored.add(Material.GLOW_BERRIES);
        rayCastIgnored.add(Material.TORCH);
        rayCastIgnored.add(Material.SOUL_TORCH);
        rayCastIgnored.add(Material.REDSTONE_TORCH);
        rayCastIgnored.add(Material.FIRE);
        rayCastIgnored.add(Material.HANGING_ROOTS);
        rayCastIgnored.add(Material.PALE_HANGING_MOSS);
        rayCastIgnored.add(Material.FERN);
        rayCastIgnored.add(Material.LARGE_FERN);
        rayCastIgnored.add(Material.TWISTING_VINES);
        rayCastIgnored.add(Material.WEEPING_VINES);
        rayCastIgnored.add(Material.LADDER);

        // Vines, Carpet

    }

    public static Raycast.BlockTargetType getBlockValidity(Block block){
        if(rayCastIgnored.contains(block.getType())) return Raycast.BlockTargetType.IGNORE;
        if(Tag.FENCES.isTagged(block.getType())) return Raycast.BlockTargetType.IGNORE;
        if(Tag.FENCE_GATES.isTagged(block.getType())) return Raycast.BlockTargetType.IGNORE;
        if(Tag.TRAPDOORS.isTagged(block.getType())) return Raycast.BlockTargetType.IGNORE;
        if(Tag.PRESSURE_PLATES.isTagged(block.getType())) return Raycast.BlockTargetType.IGNORE;
        if(Tag.BUTTONS.isTagged(block.getType())) return Raycast.BlockTargetType.IGNORE;
        if(Tag.FLOWERS.isTagged(block.getType())) return Raycast.BlockTargetType.IGNORE;
        if(Tag.ALL_SIGNS.isTagged(block.getType())) return Raycast.BlockTargetType.IGNORE;
        if(Tag.ALL_SIGNS.isTagged(block.getType())) return Raycast.BlockTargetType.IGNORE;
        if(Tag.CAVE_VINES.isTagged(block.getType())) return Raycast.BlockTargetType.IGNORE;
        if(Tag.WOOL_CARPETS.isTagged(block.getType())) return Raycast.BlockTargetType.IGNORE;
        if(block.getBlockData() instanceof Slab slab){
            if(slab.getType().equals(Slab.Type.BOTTOM)){
                return Raycast.BlockTargetType.SLAB_BOTTOM;
            }else{
                return Raycast.BlockTargetType.SLAB_TOP;
            }
        }
        return Raycast.BlockTargetType.HIT;
    }

}

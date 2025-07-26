package dijon.zombiesMain.Entities.StaticModels.Templates;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.util.Transformation;
import org.joml.Vector3f;

import java.util.UUID;

public abstract class StaticModel {

    public String modelPath;
    public NamespacedKey key;
    public Vector3f translation = new Vector3f(0, 0, 0);;
    public Vector3f scale = new Vector3f(1f, 1f, 1f);
    public Vector3f rotation = new Vector3f(0f, 0f, 0f);

    public ItemDisplay itemDisplay;

    public StaticModel currentModel = this;

    public StaticModel(String modelPath){
        this.modelPath = modelPath;
        this.key = new NamespacedKey("minecraft", modelPath);
        //translation set in higher constructor
        //scale set in higher constructor
        //rotation set in higher constructor
    }

    public ItemDisplay summon(Location location){
        return rawSummon(location, this.translation, this.scale, this.rotation);
    }

    public ItemDisplay summon(Location location, Vector3f addTranslation, Vector3f addScale, Vector3f addRotation){
        return rawSummon(location, addTranslation.add(translation), addScale.mul(scale), addRotation.add(rotation));
    }

    private ItemDisplay rawSummon(Location location, Vector3f translation, Vector3f scale, Vector3f rotation){
        itemDisplay = (ItemDisplay) location.getWorld().spawnEntity(location, EntityType.ITEM_DISPLAY);
        ItemStack diamond = new ItemStack(Material.DIAMOND);
        ItemMeta meta = diamond.getItemMeta();
        meta.setItemModel(key);
        diamond.setItemMeta(meta);
        itemDisplay.setItemStack(diamond);

        Transformation transformation = itemDisplay.getTransformation();

        if(translation != null){
            transformation.getTranslation().set(translation);
        }
        if(scale != null){
            transformation.getScale().set(scale);
        }
        if(rotation != null){
            transformation.getLeftRotation().rotateX(rotation.get(0));
            transformation.getLeftRotation().rotateY(rotation.get(1));
            transformation.getLeftRotation().rotateZ(rotation.get(2));
        }
        itemDisplay.setTransformation(transformation);
        return itemDisplay;
    }

    public void applyModel(StaticModel model){ //ONLY FOR MYSTERY BOX FUCK THE MYSTERY BOX FUCK IT FUCK IT
        applyModelChanges(model); //Empty for overrides
    }

    public void applyModelChanges(StaticModel model){
        Transformation transformation = itemDisplay.getTransformation();

        //Undo original changes
        if(currentModel.getRotation() != null){
            transformation.getLeftRotation().rotateZ(-currentModel.getRotation().get(2));
            transformation.getLeftRotation().rotateY(-currentModel.getRotation().get(1));
            transformation.getLeftRotation().rotateX(-currentModel.getRotation().get(0));
        }
        if(currentModel.getTranslation() != null){
            transformation.getTranslation().sub(currentModel.getTranslation());
        }
        if(currentModel.getScale() != null){
            transformation.getScale().set(transformation.getScale().div(currentModel.getScale()));
        }

        //Apply new changes
        if(model.getRotation() != null){
            transformation.getLeftRotation().rotateX(model.getRotation().get(0));
            transformation.getLeftRotation().rotateY(model.getRotation().get(1));
            transformation.getLeftRotation().rotateZ(model.getRotation().get(2));
        }
        if(model.getTranslation() != null){
            transformation.getTranslation().add(model.getTranslation());
        }
        if(model.getScale() != null){
            transformation.getScale().set(transformation.getScale().mul(model.getScale()));
        }

        ItemStack item = itemDisplay.getItemStack();
        ItemMeta meta = item.getItemMeta();
        meta.setItemModel(model.getKey());
        item.setItemMeta(meta);
        itemDisplay.setItemStack(item);

        itemDisplay.setTransformation(transformation);

        currentModel = model;
    }

    public void remove(){
        itemDisplay.remove();
    }

    //TRANSFORMERS

    public void rotateX(double x){
        Transformation transformation = itemDisplay.getTransformation();
        transformation.getLeftRotation().rotateX((float) x);
        itemDisplay.setTransformation(transformation);
    }

    public void rotateY(double y){
        Transformation transformation = itemDisplay.getTransformation();
        transformation.getLeftRotation().rotateY((float) y);
        itemDisplay.setTransformation(transformation);
    }

    public void rotateZ(double z){
        Transformation transformation = itemDisplay.getTransformation();
        transformation.getLeftRotation().rotateZ((float) z);
        itemDisplay.setTransformation(transformation);
    }

    public void transform(double x, double y, double z){
        Transformation transformation = itemDisplay.getTransformation();
        transformation.getTranslation().add((float) x, (float) y, (float) z);
        itemDisplay.setTransformation(transformation);
    }

    public void setTransform(double x, double y, double z){
        Transformation transformation = itemDisplay.getTransformation();
        transformation.getTranslation().set((float) x, (float) y, (float) z);
        itemDisplay.setTransformation(transformation);
    }

    public void scale(double x, double y, double z){
        Transformation transformation = itemDisplay.getTransformation();
        transformation.getScale().add((float) x, (float) y, (float) z);
        itemDisplay.setTransformation(transformation);
    }

    public void setScale(double x, double y, double z){
        Transformation transformation = itemDisplay.getTransformation();
        transformation.getScale().set((float) x, (float) y, (float) z);
        itemDisplay.setTransformation(transformation);
    }

    public void setInterpolation(){
        itemDisplay.setInterpolationDelay(0);
        itemDisplay.setInterpolationDuration(1);
    }

    public void setInterpolation(int number){
        itemDisplay.setInterpolationDelay(0);
        itemDisplay.setInterpolationDuration(number);
    }

    //GETTERS

    public Vector3f getTranslation() {
        return translation;
    }
    public Vector3f getScale() {
        return scale;
    }
    public Vector3f getRotation() {
        return rotation;
    }
    public NamespacedKey getKey() {
        return key;
    }
    public ItemDisplay getItemDisplay(){
        return itemDisplay;
    }
    public UUID getEntityUUID(){
        return itemDisplay.getUniqueId();
    }
    public StaticModel getUpdatedModel(){
        return currentModel;
    }
}

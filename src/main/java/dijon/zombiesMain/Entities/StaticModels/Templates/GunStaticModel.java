package dijon.zombiesMain.Entities.StaticModels.Templates;

import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.util.Transformation;

public abstract class GunStaticModel extends StaticModel{

    public String gunID;

    public GunStaticModel(String modelPath) {
        super(modelPath);
    }

    public String getGunID(){
        return gunID;
    }

    @Override
    public void applyModel(StaticModel model){
        applyModelChanges(model);
        if(model instanceof GunStaticModel gunStaticModel){
            this.gunID = gunStaticModel.getGunID();
        }
    }
}

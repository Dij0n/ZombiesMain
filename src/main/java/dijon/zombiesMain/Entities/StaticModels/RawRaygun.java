package dijon.zombiesMain.Entities.StaticModels;

import dijon.zombiesMain.Entities.StaticModels.Templates.GunStaticModel;
import dijon.zombiesMain.Entities.StaticModels.Templates.StaticModel;
import org.joml.Vector3f;

public class RawRaygun extends GunStaticModel {

    public RawRaygun() {
        super("rawguns/raw_raygun");
        translation = new Vector3f(0, 0, 0);
        scale = new Vector3f(0.5f, 0.5f, 0.5f);
        rotation = new Vector3f(0f, (float) Math.PI, 0f);

        gunID = "raygun";
    }
}

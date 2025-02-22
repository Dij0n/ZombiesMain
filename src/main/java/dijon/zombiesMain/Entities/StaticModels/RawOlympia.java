package dijon.zombiesMain.Entities.StaticModels;

import dijon.zombiesMain.Entities.StaticModels.Templates.GunStaticModel;
import dijon.zombiesMain.Entities.StaticModels.Templates.StaticModel;
import org.joml.Vector3f;

public class RawOlympia extends GunStaticModel {

    public RawOlympia() {
        super("rawguns/raw_olympia");
        translation = new Vector3f(0, 0, 0);
        scale = new Vector3f(0.65f, 0.65f, 0.65f);
        rotation = new Vector3f(0f, (float) Math.PI, 0f);

        gunID = "olympia";
    }
}

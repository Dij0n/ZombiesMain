package dijon.zombiesMain.Entities.StaticModels;

import dijon.zombiesMain.Entities.StaticModels.Templates.GunStaticModel;
import dijon.zombiesMain.Entities.StaticModels.Templates.StaticModel;
import org.joml.Vector3f;

public class RawColt extends GunStaticModel {

    public RawColt() {
        super("rawguns/raw_colt");
        translation = new Vector3f(0, 0, 0);
        scale = new Vector3f(0.5f, 0.5f, 0.5f);
        rotation = new Vector3f(0f, (float) -Math.PI / 2, 0f);

        gunID = "colt";
    }
}

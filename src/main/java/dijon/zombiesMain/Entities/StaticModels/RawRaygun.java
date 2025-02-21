package dijon.zombiesMain.Entities.StaticModels;

import org.joml.Vector3f;

public class RawRaygun extends StaticModel{

    public RawRaygun() {
        super("rawguns/raw_raygun");
        translation = new Vector3f(0, 0, 0);
        scale = new Vector3f(0.5f, 0.5f, 0.5f);
        rotation = new Vector3f(0f, (float) Math.PI, 0f);
    }
}

package dijon.zombiesMain.Entities.StaticModels;

import org.joml.Vector3f;

public class RawAk19 extends StaticModel{

    public RawAk19() {
        super("rawguns/raw_ak19");
        translation = new Vector3f(0, -0.2f, 0);
        scale = new Vector3f(0.5f, 0.5f, 0.5f);
        rotation = new Vector3f(0f, (float) Math.PI / 2, 0f);
    }
}

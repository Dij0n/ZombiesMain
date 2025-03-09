package dijon.zombiesMain.Entities.CustomEntities;

import dijon.zombiesMain.Entities.Templates.CustomMob;
import dijon.zombiesMain.Entities.Templates.EntityAnimator;

public class TestMob extends CustomMob {

    public TestMob() {
        super("mysterybox");
    }

    @Override
    public EntityAnimator getAnimator() {
        return new EntityAnimator(rig);
    }
}

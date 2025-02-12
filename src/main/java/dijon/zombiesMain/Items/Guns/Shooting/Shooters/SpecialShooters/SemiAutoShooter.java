package dijon.zombiesMain.Items.Guns.Shooting.Shooters.SpecialShooters;

import dijon.zombiesMain.Animation.AnimationManager;
import dijon.zombiesMain.Data.GlobalManager;
import dijon.zombiesMain.Items.Guns.BaseGuns.Gun;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.entity.Player;

public class SemiAutoShooter extends ShooterRunnable {

    public SemiAutoShooter(ZombiesMain plugin, GlobalManager gamemanager, Player p, Gun gun) {
        super(plugin, gamemanager, p, gun);
    }

    @Override
    public void start(){ //To be overridden by extensions if custom variables need to be initialized
        AnimationManager.startShootingAnimation(p, gunReference);
        fireBasicShot();
        runTaskTimer(plugin, 0, 1);
    }

    @Override
    public void run() {

        resetZoom();

        holdTimer--;
        if(holdTimer <= 0){
            gunReference.cancelShooting();
        }
    }

    @Override
    public void refresh(){
        if(holdTimer <= 5) holdTimer = 5;
        AnimationManager.startShootingAnimation(p, gunReference);
        fireBasicShot();
    }
}

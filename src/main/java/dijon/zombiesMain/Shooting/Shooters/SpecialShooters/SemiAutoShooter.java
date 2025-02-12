package dijon.zombiesMain.Shooting.Shooters.SpecialShooters;

import dijon.zombiesMain.Animation.AnimationManager;
import dijon.zombiesMain.Data.GameManager;
import dijon.zombiesMain.Data.Status;
import dijon.zombiesMain.Shooting.Guns.Gun;
import dijon.zombiesMain.Shooting.Shooters.ShooterRunnable;
import dijon.zombiesMain.Shooting.ShootingManager;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.entity.Player;

public class SemiAutoShooter extends ShooterRunnable {

    public SemiAutoShooter(ZombiesMain plugin, GameManager gamemanager, ShootingManager shootingManager, Player p, Gun gun) {
        super(plugin, gamemanager, shootingManager, p, gun);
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
            shootingManager.cancelShooting(p.getUniqueId());
        }
    }

    @Override
    public void refresh(){
        if(holdTimer <= 5) holdTimer = 5;
        AnimationManager.startShootingAnimation(p, gunReference);
        fireBasicShot();
    }
}

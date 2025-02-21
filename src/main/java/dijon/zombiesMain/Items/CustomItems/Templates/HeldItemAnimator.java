package dijon.zombiesMain.Items.CustomItems.Templates;

import dijon.zombiesMain.Animation.AnimatedHeldRig;
import dijon.zombiesMain.Animation.SoundManager;
import dijon.zombiesMain.Data.Players.PlayerDataManager;
import dijon.zombiesMain.Items.CustomItems.Interfaces.Animated;
import dijon.zombiesMain.ZombiesMain;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.UUID;

public class HeldItemAnimator {

    public Animated item;
    public Player player;

    public HeldItemAnimator(Animated item, Player player) {
        this.item = item;
        this.player = player;
    }

    public void summonRig(){

        AnimatedHeldRig rig = PlayerDataManager.getAnimatedRig(player);
        if(rig != null) return;

        rig = new AnimatedHeldRig(player, item.getCustomItem());
        rig.playAnimation("unholster");
        SoundManager.playSoundLocally(player, item.getCustomItem().getItemID() + ".unholster");

        long unHolsterTime = (long) (item.getAnimationTimes().get("unholster") * 20);

        PlayerDataManager.setAnimatedRig(player, rig);

        UUID current = rig.getRigUUID();

        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{

            if(PlayerDataManager.getAnimatedRig(player) == null) return;
            if(!PlayerDataManager.getAnimatedRig(player).getRigUUID().equals(current)) return;

            startIdleAnimation();
        }, unHolsterTime);
    }

    public void removeRig(){
        SoundManager.playSoundLocally(player, item.getCustomItem().getItemID() + ".holster");
        if(PlayerDataManager.getAnimatedRig(player) == null) return;
        PlayerDataManager.getAnimatedRig(player).killRig();
        PlayerDataManager.removeAnimatedRig(player);
    }

    public void startIdleAnimation(){
        if(PlayerDataManager.getAnimatedRig(player) == null) return;
        AnimatedHeldRig rig = PlayerDataManager.getAnimatedRig(player);
        if(player.getPassengers().isEmpty()) return;

        if(rig.getCurrentAnimation().equals("idle")) return;
        rig.playAnimation("idle");
    }

}

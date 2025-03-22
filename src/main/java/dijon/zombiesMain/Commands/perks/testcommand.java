package dijon.zombiesMain.Commands.perks;

import dijon.zombiesMain.Entities.StaticModels.Cube;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class testcommand implements CommandExecutor {

    public static Cube cube;

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        Player player = (Player) commandSender;

//        Bukkit.getScheduler().runTaskLater(ZombiesMain.instance, ()->{
//            EntityManager.summonCustomEntity(player.getLocation(), TestMob.class);
//        }, 2);

        if(cube != null){
            cube.remove();
        }

        float pitch = (float) (player.getPitch() * Math.PI / 180);
        float yaw = (float) (player.getYaw() * Math.PI / 180);

        float xzLen = (float) Math.cos(pitch);
        float x = (float) (xzLen * Math.sin(-yaw));
        float y = (float) -Math.sin(pitch);
        float z = (float) (xzLen * Math.cos(yaw));

        cube = new Cube(strings.length == 1);

        cube.summon(new Location(player.getWorld(), player.getEyeLocation().x(), player.getEyeLocation().y(), player.getEyeLocation().z()));

        cube.applyForceAtPoint(x, y, z, (float) player.getEyeLocation().getX(), (float) (player.getEyeLocation().getY()), (float) player.getEyeLocation().getZ());


        return true;
    }
}

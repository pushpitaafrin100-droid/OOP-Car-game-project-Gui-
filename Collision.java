public class Collision {

    public static boolean check(PlayerCar player,
                                EnemyCar enemy) {

        return player.getBounds()
                     .intersects(enemy.getBounds());
    }
}
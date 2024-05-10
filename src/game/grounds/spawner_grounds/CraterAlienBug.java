package game.grounds.spawner_grounds;

import game.enemies.AlienBug;
import game.enemies.Enemy;

/**
 * Class representing craters that can spawn Alien Bugs
 * Extends the Crater abstract class.
 * Created by:
 * @author Choong Yu Xin
 */
public class CraterAlienBug extends Crater{

    /**
     * Constructor for the Alien Bug Crater class
     */
    public CraterAlienBug() {
        super('u', 10, new AlienBug());
    }
}

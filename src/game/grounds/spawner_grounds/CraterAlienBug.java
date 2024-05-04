package game.grounds.spawner_grounds;

import game.enemies.AlienBug;
import game.enemies.Enemy;

public class CraterAlienBug extends Crater{


    public CraterAlienBug() {
        super('u', 10, new AlienBug());
    }
}

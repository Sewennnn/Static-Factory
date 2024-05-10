package game.grounds.spawner_grounds;

import game.enemies.SuspiciousAstronaut;

/**
 * Class representing the crater that can spawn Suspicious Astronauts
 * Created by:
 * @author Choong Yu Xin
 */
public class CraterSusAstro extends Crater{

    /**
     * Constructor for the crater suspicious astronaut class
     */
    public CraterSusAstro() {
        super('u', 5,new SuspiciousAstronaut());
    }
}

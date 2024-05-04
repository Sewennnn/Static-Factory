package game.grounds.spawner_grounds;

import game.enemies.SuspiciousAstronaut;

public class CraterSusAstro extends Crater{


    public CraterSusAstro() {
        super('u', 5,new SuspiciousAstronaut());
    }
}

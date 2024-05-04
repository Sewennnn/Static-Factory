package game.enemies;

public class SuspiciousAstronaut extends Enemy{

    public SuspiciousAstronaut() {
        super("Suspicious Astronaut",  'ඞ', 100);
    }

    @Override
    public Enemy returnNewEnemy() {
        return (new SuspiciousAstronaut());
    }
}

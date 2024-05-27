package game.enemies;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.behaviours.AttackBehaviour;

/**
 * Class that represents a Suspicious Astronaut
 * Extends the Enemy abstract class
 * Created by:
 * @author Choong Yu Xin
 */
public class SuspiciousAstronaut extends Enemy{
    private IntrinsicWeapon weapon;

    /**
     * Constructor for the Suspicious Astronaut class
     */
    public SuspiciousAstronaut() {
        super("Suspicious Astronaut",  'ඞ', 99);
        this.behaviours.put(0, new AttackBehaviour());
        // intrinsic weapon with infinite damage
        this.weapon = new IntrinsicWeapon((int) Double.POSITIVE_INFINITY, "punches");
    }

    /**
     * Returns a new instance of a Suspicious Astronaut
     * @return a new instance of a Suspicious Astronaut
     */
    @Override
    public Enemy returnNewEnemy() {
        return (new SuspiciousAstronaut());
    }


}

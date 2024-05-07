package game.enemies;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.behaviours.AttackBehaviour;

public class SuspiciousAstronaut extends Enemy{
    private IntrinsicWeapon weapon;


    public SuspiciousAstronaut() {
        super("Suspicious Astronaut",  'ඞ', 99);
        this.behaviours.put(0, new AttackBehaviour());
        // intrinsic weapon with infinite damage
        this.weapon = new IntrinsicWeapon((int) Double.POSITIVE_INFINITY, "punches");
    }

    @Override
    public Enemy returnNewEnemy() {
        return (new SuspiciousAstronaut());
    }


}

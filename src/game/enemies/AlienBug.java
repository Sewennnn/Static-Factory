package game.enemies;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.behaviours.AttackBehaviour;
import game.behaviours.PickUpBehaviour;
import game.behaviours.WanderBehaviour;

import static game.Utility.generateRandomInt;

public class AlienBug extends Enemy{
    public AlienBug() {
        super("Feature-" + generateRandomInt(100, 1000), 'a', 2);
        this.behaviours.put(999, new WanderBehaviour());
        this.behaviours.put(0, new PickUpBehaviour());
    }

    @Override
    public Enemy returnNewEnemy() {
        return(new AlienBug());
    }
}

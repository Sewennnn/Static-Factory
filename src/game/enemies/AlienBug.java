package game.enemies;

import edu.monash.fit2099.demo.mars.behaviours.FollowBehaviour;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.Ability;
import game.behaviours.DropBehaviour;
import game.behaviours.PickupBehaviour;

import static game.Utility.generateRandomInt;

public class AlienBug extends Enemy{



    public AlienBug() {
        super("Feature-" + generateRandomInt(100, 1000), 'a', 2);
        this.addCapability(Ability.ENTER_SPACESHIP);
//        super.behaviours.put(0, new DropBehaviour());
//        super.behaviours.put(1, new PickupBehaviour());
//        super.behaviours.put(1, new FollowBehaviour());
    }

    @Override
    public Enemy returnNewEnemy() {
        return(new AlienBug());
    }
}

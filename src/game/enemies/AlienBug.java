package game.enemies;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

import static game.Utility.generateRandomInt;

public class AlienBug extends Enemy{



    public AlienBug() {
        super("Feature-" + generateRandomInt(100, 1000), 'a', 2);
    }

    @Override
    public Enemy returnNewEnemy() {
        return(new AlienBug());
    }
}

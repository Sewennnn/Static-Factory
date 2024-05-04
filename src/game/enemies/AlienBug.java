package game.enemies;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

public class AlienBug extends Enemy{



    public AlienBug() {
        super("Alien Bug", 'a', 0);
    }

    @Override
    public Enemy returnNewEnemy() {
        return(new AlienBug());
    }
}

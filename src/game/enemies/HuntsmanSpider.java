package game.enemies;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.behaviours.AttackBehaviour;

/**
 * Class representing a Huntsman Spider
 * Extends the Enemy abstract class
 * Created by:
 * @author Liong Kah Yee, Choong Yu Xin
 */
public class HuntsmanSpider extends Enemy {
    //private Map<Integer, Behaviour> behaviours = new HashMap<>();
    private IntrinsicWeapon weapon;

    /**
     * Constructor for creating a huntsman spider.
     * Is displayed as '8' on game map.
     * Has 25 percent hit rate, and 1 damage done if hit.
     */
    public HuntsmanSpider() {
        super("Huntsman Spider", '8', 1);
        this.weapon = new IntrinsicWeapon(1, "kicks", 25);

        super.behaviours.put(0, new AttackBehaviour());
    }

    /**
     * Creates a new instance of a huntsman spider.
     *
     * @return A new instance of the huntsman spider.
     */

    @Override
    public Enemy returnNewEnemy() {
        return new HuntsmanSpider();
    }

    /**
     * Retrieves the intrinsic weapon of the huntsman spider.
     *
     * @return The intrinsic weapon of the huntsman spider.
     */
    @Override
    public IntrinsicWeapon getIntrinsicWeapon() {
        return this.weapon;
    }
}

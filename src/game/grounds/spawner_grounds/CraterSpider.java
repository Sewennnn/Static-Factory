package game.grounds.spawner_grounds;

import game.enemies.HuntsmanSpider;


/**
 * Class that creates a crater on the map that spawns Huntsman Spiders.
 * Extends the EnemySpawner abstract class.
 * Created by
 * @author Choong Yu Xin
 */
public class CraterSpider extends Crater {

    /**
     * Constructor that creates a crater.
     * This particular crater has a spawn rate of 5 percent and will randomly spawn Huntsman Spiders.
     */
    public CraterSpider() {
        super('u', 5, new HuntsmanSpider());
    }


}

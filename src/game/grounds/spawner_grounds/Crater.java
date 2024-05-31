package game.grounds.spawner_grounds;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.utilities.Utility;
import game.enemies.Enemy;

/**
 * Abstract class that creates a mob spawner(a ground which randomly spawns a certain type of enemy.)
 * Extends from Ground abstract class.
 * Created by
 * @author Choong Yu Xin
 */
public abstract class Crater extends Ground{


    private int spawnRate;

    private Enemy enemy;

    /**
     * Constructor to create mob spawner.
     *
     * @param displayChar Character representing the enemy spawner on the map
     * @param spawnRate   The rate at which enemies are spawned
     * @param enemy       The type of enemy spawned by this spawner
     */
    public Crater(char displayChar, int spawnRate, Enemy enemy){
        super(displayChar);
        this.spawnRate = spawnRate;
        this.enemy = enemy;

    }


    /**
     * Randomly spawn an enemy(with a specified spawnRate) nearby if that particular location does not contain any actor.
     *
     * @param location The location of the spawner on the map
     */
    @Override
    public void tick(Location location) {
        if(!location.containsAnActor()){
            if(Utility.generateRandomInt(0, 101) <= spawnRate){
                location.addActor(enemy.returnNewEnemy());

            }

        }

    }
}

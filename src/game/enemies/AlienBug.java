package game.enemies;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Ability;
import game.behaviours.FollowBehaviour;
import game.behaviours.PickUpBehaviour;

import java.util.List;

import static game.utilities.Utility.generateRandomInt;

/**
 * Constructor for the Alien Bug class
 * Extends the Enemy abstract class
 * Created by:
 * @author Choong Yu Xin, Tho Jun Quan
 */
public class AlienBug extends Enemy{
    public AlienBug() {
        super("Feature-" + generateRandomInt(100, 1000), 'a', 2);
        this.addCapability(Ability.ENTER_SPACESHIP);
        super.behaviours.put(1, new PickUpBehaviour());
        super.behaviours.put(2, new FollowBehaviour());
    }

    /**
     * Returns a new instance of an Alien Bug
     * @return a new instance of an Alien Bug
     */
    @Override
    public Enemy returnNewEnemy() {
        return(new AlienBug());
    }

    /**
     * What happens when the Alien Bug is killed
     * @param actor the perpetrator
     * @param map where the actor fell unconscious
     * @return a string representing an Alien Bug being killed
     */
    @Override
    public String unconscious(Actor actor, GameMap map) {
        List<Item> items = this.getItemInventory();
        for(Item item: items){
            actor.removeItemFromInventory(item);
            map.locationOf(this).addItem(item);
        }
        map.removeActor(this);
        return this + " met their demise at the hand of " + actor;
    }

}
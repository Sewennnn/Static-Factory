package game.enemies;

import edu.monash.fit2099.demo.mars.behaviours.FollowBehaviour;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.Ability;
import game.behaviours.DropBehaviour;
import game.behaviours.PickupBehaviour;

import java.util.List;

import static game.Utility.generateRandomInt;

public class AlienBug extends Enemy{



    public AlienBug() {
        super("Feature-" + generateRandomInt(100, 1000), 'a', 2);
        this.addCapability(Ability.ENTER_SPACESHIP);
        super.behaviours.put(1, new PickupBehaviour());
//        super.behaviours.put(2, new FollowBehaviour());
    }

    @Override
    public Enemy returnNewEnemy() {
        return(new AlienBug());
    }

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

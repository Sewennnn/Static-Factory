package game.enemies;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.behaviours.AttackBehaviour;
import game.behaviours.FollowBehaviour;
import game.behaviours.PickUpBehaviour;
import game.behaviours.WanderBehaviour;

import java.util.List;

import static game.Utility.generateRandomInt;

public class AlienBug extends Enemy{
    public AlienBug() {
        super("Feature-" + generateRandomInt(100, 1000), 'a', 2);
        this.behaviours.put(999, new WanderBehaviour());
        this.behaviours.put(0, new PickUpBehaviour());
        this.behaviours.put(998, new FollowBehaviour());
    }

    @Override
    public Enemy returnNewEnemy() {
        return(new AlienBug());
    }

    @Override
    public String unconscious(Actor actor, GameMap map){
        Location actorLoc = map.locationOf(this);
        List<Item> items = this.getItemInventory();
        for (Item item: items){
            actorLoc.addItem(item);
        }
        map.removeActor(this);
        return this + " met their demise at the hand of " + actor;
    }
}

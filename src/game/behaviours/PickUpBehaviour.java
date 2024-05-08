package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.items.PickUpAction;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Utility;

import java.util.List;

public class PickUpBehaviour implements Behaviour {
    @Override
    public Action getAction(Actor actor, GameMap map){
        Location actorLocation = map.locationOf(actor);
        List<Item> groundItems = actorLocation.getItems();
        int itemCount = groundItems.size();
        if (itemCount == 1) {
            return new PickUpAction(groundItems.get(0));
        } else if (itemCount >= 1){
            return new PickUpAction(groundItems.get(Utility.generateRandomInt(0, itemCount-1)));
        }
        return null;
    }
}

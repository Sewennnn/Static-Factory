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
    public Action getAction(Actor actor, GameMap map) {
        if (!map.locationOf(actor).getItems().isEmpty()) {
            Item item = map.locationOf(actor).getItems().get(0);
            return new PickUpAction(item);
        }
        return null;
    }
}



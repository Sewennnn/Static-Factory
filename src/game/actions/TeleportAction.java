package game.actions;

import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

public class TeleportAction extends MoveActorAction {

    private Item item;

    private Location moveToLocation;
    private String destination;

    public TeleportAction(Location moveToLocation, String direction, Item item) {
        super(moveToLocation, direction);
        this.moveToLocation = moveToLocation;
        this.destination = direction;
        this.item = item;

    }

    @Override
    public String execute(Actor actor, GameMap map) {

        if(moveToLocation.containsAnActor()){
//            for (Exit exit : moveToLocation.getExits()){
//                Location destination = exit.getDestination();
//                if(!destination.containsAnActor() && destination.canActorEnter(actor)){
//                    map.moveActor(actor, destination);
//                    return menuDescription(actor);
//                }
//            }
            return "There is an obstruction at the teleport site, failed to teleport, please try again!";
        }
        map.moveActor(actor, moveToLocation);
        return menuDescription(actor);
    }

    @Override
    public String menuDescription(Actor actor) {
        String msg = "Teleport with " + item.toString();
        return msg;
    }
}

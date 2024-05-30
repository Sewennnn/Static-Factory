package game.actions;

import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

public class TravelAction extends MoveActorAction {
    private Location moveToLocation;
    private String destination;


    public TravelAction(Location moveToLocation, String direction) {
        super(moveToLocation, direction);
        this.moveToLocation = moveToLocation;
        this.destination = direction;

    }

    @Override
    public String execute(Actor actor, GameMap map) {
        if(moveToLocation.containsAnActor()){
            for (Exit exit : moveToLocation.getExits()){
                Location destination = exit.getDestination();
                if(!destination.containsAnActor() && destination.canActorEnter(actor)){
                    map.moveActor(actor, destination);
                    return menuDescription(actor);
                }
            }
            return "There is an obstruction at the teleport site, failed to teleport, please try again!";
        }
        map.moveActor(actor, moveToLocation);
        return menuDescription(actor);
    }

    @Override
    public String menuDescription(Actor actor) {
        String msg = actor + " travels to " + this.destination;
        return msg;
    }
}

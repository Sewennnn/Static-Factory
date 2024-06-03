package game.actions;

import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * The TravelAction class represents an action that moves an actor to a specified location within the game map.
 * It extends the MoveActorAction class and provides functionality to describe and execute travel actions.
 * @author Choong Yu Xin
 */
public class TravelAction extends MoveActorAction {
    private Location moveToLocation;
    private String destination;


    /**
     * Constructs a TravelAction.
     * @param moveToLocation the location to which the actor will travel.
     * @param direction a description of the direction or destination.
     */
    public TravelAction(Location moveToLocation, String direction) {
        super(moveToLocation, direction);
        this.moveToLocation = moveToLocation;
        this.destination = direction;

    }

    /**
     * Executes the travel action. If the target location contains an actor, the travel fails.
     * Otherwise, the actor is moved to the target location and a travel message is generated.
     * @param actor the actor performing the travel action.
     * @param map the game map containing the actor.
     * @return a message indicating the result of the travel action.
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        if(moveToLocation.containsAnActor()){
            return "There is an obstruction at the teleport site, failed to teleport, please try again!";
        }
        map.moveActor(actor, moveToLocation);
        return menuDescription(actor);
    }

    /**
     * Generates a description of the travel action for display in the menu.
     * @param actor the actor performing the travel action.
     * @return a string describing the travel action.
     */
    @Override
    public String menuDescription(Actor actor) {
        String msg = actor + " travels to " + this.destination;
        return msg;
    }
}

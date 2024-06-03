package game.actions;

import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.items.Teleportable;

/**
 * The TeleportAction class represents an action that teleports an actor to a specified location within the game map.
 * It extends the MoveActorAction class.
 * @author Choong Yu Xin
 */
public class TeleportAction extends MoveActorAction {

    private Teleportable teleportable;

    private Location moveToLocation;
    private String destination;

    /**
     * Constructs a TeleportAction.
     *
     * @param moveToLocation the location to which the actor will be teleported.
     * @param direction a description of the direction or destination.
     * @param teleportable the teleportable item used for teleportation.
     */
    public TeleportAction(Location moveToLocation, String direction, Teleportable teleportable) {
        super(moveToLocation, direction);
        this.moveToLocation = moveToLocation;
        this.destination = direction;
        this.teleportable = teleportable;

    }

    /**
     * Executes the teleport action. If the target location contains an actor, the teleportation fails.
     * Otherwise, the actor is moved to the target location and a teleportation message is generated.
     *
     * @param actor the actor performing the teleport action.
     * @param map the game map containing the actor.
     * @return a message indicating the result of the teleport action.
     */
    @Override
    public String execute(Actor actor, GameMap map) {

        if(moveToLocation.containsAnActor()){

            return "There is an obstruction at the teleport site, failed to teleport, please try again!";
        }
        map.moveActor(actor, moveToLocation);
        return this.teleportable.isTeleportable(actor, moveToLocation);
    }

    /**
     * Generates a description of the teleport action for display in the menu.
     *
     * @param actor the actor performing the teleport action.
     * @return a string describing the teleport action.
     */
    @Override
    public String menuDescription(Actor actor) {
        String msg = "Teleport with " + this.teleportable.toString();
        return msg;
    }
}

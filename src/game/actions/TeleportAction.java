package game.actions;

import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.items.Teleportable;

public class TeleportAction extends MoveActorAction {

    private Teleportable teleportable;

    private Location moveToLocation;
    private String destination;

    public TeleportAction(Location moveToLocation, String direction, Teleportable teleportable) {
        super(moveToLocation, direction);
        this.moveToLocation = moveToLocation;
        this.destination = direction;
        this.teleportable = teleportable;

    }

    @Override
    public String execute(Actor actor, GameMap map) {

        if(moveToLocation.containsAnActor()){

            return "There is an obstruction at the teleport site, failed to teleport, please try again!";
        }
        map.moveActor(actor, moveToLocation);
        return this.teleportable.isTeleportable(actor, moveToLocation);
    }

    @Override
    public String menuDescription(Actor actor) {
        String msg = "Teleport with " + this.teleportable.toString();
        return msg;
    }
}

package game.actions;

import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.positions.Location;

public class TravelAction extends MoveActorAction {
    private Location moveToLocation;
    private String destination;


    public TravelAction(Location moveToLocation, String direction) {
        super(moveToLocation, direction);
        this.moveToLocation = moveToLocation;
        this.destination = direction;

    }
}

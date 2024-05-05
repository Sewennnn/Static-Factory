package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Status;

import static java.lang.Math.sqrt;

public class FollowBehaviour implements Behaviour {

    @Override
    public Action getAction(Actor actor, GameMap map) {
        Location actorLoc = map.locationOf(actor);
        Actor target = null;

        for (Exit exit : actorLoc.getExits()) {
            Location destination = exit.getDestination();
            if (destination.containsAnActor()) {
                Actor exitActor = destination.getActor();
                if (exitActor != null && exitActor.hasCapability(Status.FOLLOWABLE)) {
                    target = exitActor;
                }
            }
        }

        if (target == null) {
            return null;
        }

        Location targetLoc = map.locationOf(target);
        int currentDistance = distance(actorLoc, targetLoc);
        for (Exit exit: actorLoc.getExits()){
            Location destination = exit.getDestination();
            if (destination.canActorEnter(actor)){
                int newDistance = distance(destination, targetLoc);
                if (newDistance < currentDistance){
                    return new MoveActorAction(destination, exit.getName());
                }
            }
        }
        return null;
    }

    private int distance(Location a, Location b){
        return (int)Math.floor(Math.sqrt(Math.pow(b.x()-a.x(), 2) + Math.pow(b.y()-a.y(),2)));
    }
}

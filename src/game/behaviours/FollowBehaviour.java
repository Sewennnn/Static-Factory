package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Status;
import game.actions.AttackAction;

/**
 * Class that implements the Behaviour interface to allow an actor to follow a target on the game map.
 * Implements the Behaviour interface
 * Created by:
 * @author Tho Jun Quan
 */
public class FollowBehaviour implements Behaviour {
    Actor target;

    /**
     * Allows an actor to follow a target on the game map
     * @param actor the Actor acting
     * @param map the GameMap containing the Actor
     * @return a MoveActorAction if the actor can move or DoNothingAction if the actor cannot move or null if there is no
     * target to follow
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        for (Exit exit: map.locationOf(actor).getExits()){
            Location currentExit = exit.getDestination();
            if (currentExit.containsAnActor()){
                if (currentExit.getActor().hasCapability(Status.HOSTILE_TO_ENEMY)) {
                    target = currentExit.getActor();
                }
            }
        }
        if (target == null){
            return null;
        }
        Location here = map.locationOf(actor);
        Location there = map.locationOf(target);

        int currentDistance = distance(here, there);
        for (Exit exit : here.getExits()) {
            Location destination = exit.getDestination();
            if (destination.canActorEnter(actor)) {
                int newDistance = distance(destination, there);
                if (newDistance < currentDistance) {
                    return new MoveActorAction(destination, exit.getName());
                }
            }
        }
        return new DoNothingAction();
    }

    /**
     * Computes the distance between two actors on the game map
     * @param a location of the first actor
     * @param b location of the second actor
     * @return the Manhattan distance between two actors if an actor can only move in four cardinal directions
     */
    private int distance(Location a, Location b) {
        return Math.abs(a.x() - b.x()) + Math.abs(a.y() - b.y());
    }

}

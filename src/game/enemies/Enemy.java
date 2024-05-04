package game.enemies;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.AttackAction;
import game.behaviours.AttackBehaviour;
import game.Status;
import game.behaviours.WanderBehaviour;

import java.util.HashMap;
import java.util.Map;

/**
 * Abstract class representing an enemy actor in the game. Enemy actors have behaviors
 * and capabilities that distinguish them from other actors.
 * Created by
 * @author Choong Yu Xin
 */
public abstract class Enemy extends Actor {

    private Map<Integer, Behaviour> behaviours = new HashMap<>();


    /**
     * The constructor of the Enemy class.
     * @param name The name of the enemy actor.
     * @param displayChar The character representing the enemy actor in the game display.
     * @param hitPoints   The initial hit points of the enemy actor.
     */
    public Enemy(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.behaviours.put(999, new WanderBehaviour());
        this.behaviours.put(0, new AttackBehaviour());
        addCapability(Status.ENEMY);
    }

    /**
     * Abstract method for creating a new instance of an enemy actor.
     * Subclasses implement this method to return a new instance of themselves(Eg. Huntsman spider class).
     *
     * @return A new instance of the enemy actor.
     */
    public abstract Enemy returnNewEnemy();


    /**
     * Determines the action to be taken by the enemy actor during its turn.
     *
     * @param actions    Collection of possible actions for the enemy actor.
     * @param lastAction The action taken by the enemy actor in the previous turn.
     * @param map        The game map containing the enemy actor.
     * @param display    The I/O object for displaying messages.
     * @return The action to be taken by the enemy actor during its turn.
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        for (Behaviour behaviour : behaviours.values()) {
            Action action = behaviour.getAction(this, map);
            if(action != null)
                return action;
        }
        return new DoNothingAction();
    }

    /**
     * Determines the allowable actions for the enemy actor when interacting with another actor.
     *
     * @param otherActor The actor with which the enemy actor is interacting.
     * @param direction  The direction of the interaction.
     * @param map        The game map containing the enemy actor.
     * @return The list of allowable actions for the enemy actor.
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        if(otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)){
            actions.add(new AttackAction(this, direction));
        }
        return actions;

    }


}


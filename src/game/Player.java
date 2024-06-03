package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Menu;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.utilities.FancyMessage;

/**
 * Class representing the Player.
 * Created by:
 * @author Adrian Kristanto
 * Modified by:
 *
 */
public class Player extends Actor {
    /**
     * Constructor.
     *
     * @param name        Name to call the player in the UI
     * @param displayChar Character to represent the player in the UI
     * @param hitPoints   Player's starting number of hitpoints
     */
    public Player(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.addCapability(Status.HOSTILE_TO_ENEMY);
        this.addCapability(Ability.ENTER_SPACESHIP);
    }

    /**
     * Defines the behavior of the player during their turn.
     *
     * @param actions    List of available actions for the player
     * @param lastAction The last action performed by the player
     * @param map        The game map
     * @param display    The display interface for the game
     * @return The action chosen by the player
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        display.println(name + "\n" + "HP:" +
                this.getAttribute(BaseActorAttributes.HEALTH) + "/" +
                this.getAttributeMaximum(BaseActorAttributes.HEALTH) + "\n" +
                "Balance: " + this.getBalance());

        // Handle multi-turn Actions
        if (lastAction.getNextAction() != null)
            return lastAction.getNextAction();

        // return/print the console menu
        Menu menu = new Menu(actions);
        return menu.showMenu(this, display);
    }

    /**
     * Defines the behavior of the player when they become unconscious(run out of HP).
     *
     * @param actor The actor representing the player
     * @param map   The game map
     * @return A message indicating the player is fired
     */
    @Override
    public String unconscious(Actor actor, GameMap map) {
        super.unconscious(actor, map);
        return FancyMessage.YOU_ARE_FIRED;
    }

    /**
     * Retrieves the intrinsic weapon of the player.
     * Player has hitRate 5, and has damage of 1HP if successfully hits enemy.
     * @return The intrinsic weapon of the player
     */
    @Override
    public IntrinsicWeapon getIntrinsicWeapon() {

        return new IntrinsicWeapon(1, "kicks", 5);
    }
}

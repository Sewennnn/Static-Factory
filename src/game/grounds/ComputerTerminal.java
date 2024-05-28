package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.PrintAction;
import game.items.Astley;
import game.items.DragonSlayerReplica;
import game.items.foods.EnergyDrink;
import game.items.ToiletPaperRoll;

/**
 * Class that represents a computer terminal that can be used to print PrintableItems
 */
public class ComputerTerminal extends Ground {

    /**
     * Constructor for the computer terminal class
     */
    public ComputerTerminal() {
        super('=');
    }

    /**
     * ActionList of Actions that a computer terminal can perform
     * @param actor the Actor acting
     * @param location the current Location
     * @param direction the direction of the Ground from the Actor
     * @return an ActionList of Actions that a computer terminal can perform
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actionList = new ActionList();
        actionList.add(new PrintAction(new EnergyDrink()));
        actionList.add(new PrintAction(new DragonSlayerReplica()));
        actionList.add(new PrintAction(new ToiletPaperRoll()));
        actionList.add(new PrintAction(new Astley()));
        return actionList;
    }

}

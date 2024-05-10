package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.PrintAction;
import game.items.DragonSlayerReplica;
import game.items.foods.EnergyDrink;
import game.items.ToiletPaperRoll;

public class ComputerTerminal extends Ground {

    public ComputerTerminal() {
        super('=');
    }

    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actionList = new ActionList();
        actionList.add(new PrintAction(new EnergyDrink()));
        actionList.add(new PrintAction(new DragonSlayerReplica()));
        actionList.add(new PrintAction(new ToiletPaperRoll()));
        return actionList;
    }

}

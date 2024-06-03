package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.PrintAction;
import game.actions.TravelAction;
import game.items.Astley;
import game.items.DragonSlayerReplica;
import game.items.PrintableItem;
import game.items.Theseus;
import game.items.foods.EnergyDrink;
import game.sellables.ToiletPaperRoll;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


/**
 * Class that represents a computer terminal that can be used to print PrintableItems
 * @author Choong Yu Xin
 */
public class ComputerTerminal extends Ground {

    private final List<PrintableItem> printables = new ArrayList<>(Arrays.asList(new EnergyDrink(), new DragonSlayerReplica(), new ToiletPaperRoll(), new Theseus(), new Astley()));
    private HashMap<Location, String> travelMaps;

    /**
     * Constructor for the computer terminal class
     */
    public ComputerTerminal( HashMap<Location, String> travelMaps) {

        super('=');
        this.travelMaps = travelMaps;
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
        for(PrintableItem printable: this.printables){
            actionList.add(new PrintAction(printable));

        }
        for(Location locationDestination: travelMaps.keySet()){
            actionList.add(new TravelAction(locationDestination, travelMaps.get(locationDestination)));

        }

        return actionList;
    }

}

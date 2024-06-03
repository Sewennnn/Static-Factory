package game.behaviours;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.utilities.Utility;


import java.util.List;

/**
 * Represents the behavior of dropping fruit at a location based on a given drop rate.
 * Created by:
 * @author Liong Kah Yee
 */
public class DropFruitBehaviour {
    /**
     * Drops fruit at the specified location based on the given drop rate.
     *
     * @param location The location where the fruit should be dropped.
     * @param fruit The fruit item to be dropped.
     * @param dropFruitRate The rate at which fruit should be dropped (0-100).
     */
    public void dropFruit(Location location, Item fruit, int dropFruitRate){
        if(Utility.generateRandomInt(0, 101) <= dropFruitRate){
            List<Exit> possible_location = location.getExits();
            int random_no = Utility.generateRandomInt(0, possible_location.size()-1);
            Exit exit = possible_location.get(random_no);
            Location adjacentLocation = exit.getDestination();
            adjacentLocation.addItem(fruit);
        }
    }
}

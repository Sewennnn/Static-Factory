package game.behaviours;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.Utility;

import java.util.List;

public class DropFruitBehaviour {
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

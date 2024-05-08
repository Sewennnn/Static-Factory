package game.grounds.trees;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.Utility;
import game.items.foods.Edible;

import java.util.List;

/**
 * Abstract class to create a tree on the map.
 * Created by:
 * @author Choong Yu Xin
 */
public abstract class Tree extends Ground {
    private int age ;
    private Item fruit;
    private int dropFruitRate;



    /**
     * Constructor to create a Tree object.
     *
     * @param character      Character representing the tree on the map
     * @param fruit          The type of fruit produced by the tree
     * @param dropFruitRate  The rate at which the tree drops fruits
     */
    public Tree(char character, Item fruit, int dropFruitRate) {
        super(character);
        this.age = 0;
        this.dropFruitRate = dropFruitRate;
        this.fruit = fruit;

    }

    /**
     * Increment the age of the tree and check if it's time to mature(will mature at 5 tick).
     * Drop fruits based on the dropFruitRate.
     *
     * @param location The location of the tree on the map
     */
    @Override
    public void tick(Location location){
        age++;
        if(age == 5){
            location.setGround(mature());
        }
        if(dropFruits()){
            List<Exit> possible_location = location.getExits();
            int random_no = Utility.generateRandomInt(0, possible_location.size());
            Exit exit = possible_location.get(random_no);
            Location adjacentLocation = exit.getDestination();
            adjacentLocation.addItem(fruit);

        }

    }


    /**
     * Determine if the tree drops fruits based on the dropFruitRate.
     *
     * @return true if the tree drops fruits, false otherwise
     */
    public boolean dropFruits(){
            if(Utility.generateRandomInt(0, 101) <= dropFruitRate){
                return true;

            }
            return false;
    }



    /**
     * Method to grow the tree to mature state.
     *
     * @return a new instance of the mature tree or the mature tree if the tree is already mature.
     */
    protected abstract Tree mature();


}

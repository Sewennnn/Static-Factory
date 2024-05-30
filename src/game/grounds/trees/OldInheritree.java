package game.grounds.trees;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.behaviours.DropFruitBehaviour;
import game.items.foods.OldInheritreeFruit;

/**
 * Class to create an old Inheritree.
 * Created by
 * @author Choong Yu Xin
 */
public class OldInheritree implements TreeState {
    private final Item fruit = new OldInheritreeFruit();
    private final int dropFruitRate = 20;
    private final DropFruitBehaviour dropFruitBehaviour = new DropFruitBehaviour();

    @Override
    public void tick(Location location, Tree tree){
        dropFruitBehaviour.dropFruit(location, fruit, dropFruitRate);
    }

    @Override
    public DropFruitBehaviour getDropFruitBehaviour(){
        return dropFruitBehaviour;
    }
    @Override
    public char getDisplayChar() {
        return 'T';
    }
}

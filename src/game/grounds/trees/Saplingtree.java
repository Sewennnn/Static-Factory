package game.grounds.trees;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.behaviours.DropFruitBehaviour;
import game.items.foods.YoungInheritreeFruit;
/**
 * Class representing the sapling state of a tree.
 * It can grow to YoungInheritree and produce fruits
 * Created by:
 * @author Liong Kah Yee
 */

public class Saplingtree implements TreeState{
    private int saplingAge = 0;
    private static final int matureAge = 6;
    private final Item fruit = new YoungInheritreeFruit();
    private final int dropFruitRate = 30;
    private final DropFruitBehaviour dropFruitBehaviour = new DropFruitBehaviour();

    /**
     * Updates the state of the tree for the next tick. If the sapling age
     * reaches maturity, the tree transitions to the young inheritree state.
     * Otherwise, it checks if fruits should be dropped based on the drop fruit rate.
     *
     * @param location The location of the tree on the map.
     * @param tree The tree object whose state is being updated.
     */
    @Override
    public void tick(Location location, Tree tree) {
        saplingAge++;
        if (saplingAge >= matureAge) {
            tree.setTreeState(new YoungInheritree());
        } else {
            dropFruitBehaviour.dropFruit(location, fruit, dropFruitRate);
        }
    }

    /**
     * Returns the character representing the sapling state on the map.
     *
     * @return The character representing the sapling state.
     */
    @Override
    public char getDisplayChar() {
        return 't';
    }
}

package game.grounds.trees;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.behaviours.DropFruitBehaviour;
import game.items.foods.YoungInheritreeFruit;

public class Saplingtree implements TreeState{
    private int saplingAge = 0;
    private static final int matureAge = 6;
    private final Item fruit = new YoungInheritreeFruit();
    private final int dropFruitRate = 30;
    private final DropFruitBehaviour dropFruitBehaviour = new DropFruitBehaviour();

    @Override
    public void tick(Location location, Tree tree) {
        saplingAge++;
        if (saplingAge >= matureAge) {
            tree.setTreeState(new YoungInheritree());
        } else {
            dropFruitBehaviour.dropFruit(location, fruit, dropFruitRate);
        }
    }
    @Override
    public DropFruitBehaviour getDropFruitBehaviour() {
        return dropFruitBehaviour;
    }

    @Override
    public char getDisplayChar() {
        return 't';
    }
}

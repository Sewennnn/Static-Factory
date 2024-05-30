package game.grounds.trees;

import edu.monash.fit2099.engine.positions.Location;
import game.behaviours.DropFruitBehaviour;

public class Sprouttree implements TreeState{
    int sproutAge = 0;
    private static final int matureAge = 3;

    @Override
    public void tick(Location location, Tree tree) {
        sproutAge++;
        if (sproutAge >= matureAge) {
            tree.setTreeState(new Saplingtree());
        }
    }

    @Override
    public DropFruitBehaviour getDropFruitBehaviour() {
        return null;
    }

    @Override
    public char getDisplayChar() {
        return ',';
    }
}

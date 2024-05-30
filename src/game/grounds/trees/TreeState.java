package game.grounds.trees;

import edu.monash.fit2099.engine.positions.Location;
import game.behaviours.DropFruitBehaviour;

public interface TreeState {
    void tick(Location location, Tree tree);
    DropFruitBehaviour getDropFruitBehaviour();
    char getDisplayChar();
}

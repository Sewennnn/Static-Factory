package game.grounds.trees;

import game.items.fruits.YoungInheritreeFruit;

/**
 * Class to create a young Inheritree.
 * The Inheritree can grow to mature and produce fruits.
 * Created by
 * @author Choong Yu Xin
 */
public class YoungInheritree extends Tree {


    /**
     * Constructor to create a YoungInheritree.
     * It can drop young Inheritree fruits with a dropRate of 30.
     */
    public YoungInheritree() {
        super('t', new YoungInheritreeFruit(), 30);
    }

    /**
     * Method to make the tree grow mature.
     *
     * @return a new instance of the matured tree(OldInheritree)
     */
    @Override
    protected Tree mature() {
        return new OldInheritree();
    }
}
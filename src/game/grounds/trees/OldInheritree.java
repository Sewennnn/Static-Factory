package game.grounds.trees;

import game.items.fruits.OldInheritreeFruit;

/**
 * Class to create an old Inheritree.
 * Created by
 * @author Choong Yu Xin
 */
public class OldInheritree extends Tree {

    /**
     * Constructor to create an OldInheritree.
     * It can drop old Inheritree fruits with a dropRate of 20.
     *
     */
    public OldInheritree() {
        super('T', new OldInheritreeFruit(), 20);
    }


    /**
     * Tree is already mature, so just return the tree object.
     *
     * @return a new instance of the matured tree(OldInheritree)
     */

    @Override
    protected Tree mature() {
        return this;
    }
}

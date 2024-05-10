package game.items;

import edu.monash.fit2099.engine.actors.Actor;

public interface PrintableItem {

    int getCredit();
    int creditTaken();
    boolean getPrintSuccessful();

    String print(Actor owner);
}

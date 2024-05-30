package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.sellables.Sellable;
import game.Status;

public class SellAction extends Action {
    private Sellable sellable;

    public SellAction(Sellable sellable){
        this.sellable = sellable;
    }
    @Override
    public String execute(Actor actor, GameMap map) {
        for (Exit exit: map.locationOf(actor).getExits()){
            Location surrounding = exit.getDestination();
            if (surrounding.containsAnActor()){
                Actor buyer = surrounding.getActor();
                if (buyer.hasCapability(Status.CAN_SELL_TO)){
                    return sellable.sellItem(actor, buyer, map);
                }
            }
        }
        return null;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor.toString() + " sells " + sellable;
    }
}

package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.items.PrintableItem;

public class PrintAction extends Action {

    private PrintableItem item;


    public PrintAction(PrintableItem item){
        this.item = item;

    }


    @Override
    public String execute(Actor actor, GameMap map) {
        return this.item.print(actor);
    }


    @Override
    public String menuDescription(Actor actor) {
        String msg = actor.toString() + " purchases " + item.toString()+ " for " + String.valueOf(item.getCredit()) + " credits";
        return msg;
    }
}

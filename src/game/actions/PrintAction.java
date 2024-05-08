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
        String msg ;
        int creditTaken = item.creditTaken();

        if (item.getPrintSuccessful()){
            if(actor.getBalance() >= creditTaken){
                actor.deductBalance(creditTaken);
                item.print(actor);
                msg = actor.toString() + " successfully purchased " + item.toString() + " for " + String.valueOf(creditTaken) + " credits";
            }
            else{
                msg = actor.toString() + " does not have enough balance. Purchase failed.";
            }
        }else{
            msg = String.valueOf(creditTaken) + " credits are taken from Intern, but " + actor.toString() + " doesn't receive anything in return!" ;
        }

        return msg;
    }

    @Override
    public String menuDescription(Actor actor) {
        String msg = actor.toString() + " purchases " + item.toString()+ " for " + String.valueOf(item.getCredit()) + " credits";
        return msg;
    }
}

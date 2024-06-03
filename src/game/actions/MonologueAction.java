package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Monologist;

public class MonologueAction extends Action {
    private Monologist monologist;

    public MonologueAction(Monologist monologist){
        this.monologist = monologist;
    }
    @Override
    public String execute(Actor actor, GameMap map) {
        return monologist + ": " + monologist.createMonologue(actor);
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " listens to " + monologist;
    }
}

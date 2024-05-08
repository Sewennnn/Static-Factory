package game.items;


import edu.monash.fit2099.engine.actors.Actor;
import game.items.foods.Edible;

import static game.Utility.generateRandomInt;

public class EnergyDrink extends Edible implements PrintableItem{

    private static final int ERRORRATE = 20;
    private static final int CREDIT = 10;
    private boolean printSuccessful;


    public EnergyDrink() {
        super("Energy Drink", '*', true, 1);
        this.printSuccessful = true;


    }

    @Override
    public int getCredit(){
        return CREDIT;
    }



    @Override
    public int creditTaken(){

        if (ERRORRATE >= generateRandomInt(0, 101)) {
            return (CREDIT * 2);

        }
        else return CREDIT;
    }

    @Override
    public boolean getPrintSuccessful() {
        return this.printSuccessful;
    }

    @Override
    public void print(Actor owner) {
        owner.addItemToInventory(new EnergyDrink());

    }

}

package game;

import java.util.HashMap;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.World;
import edu.monash.fit2099.engine.weapons.WeaponItem;
import game.grounds.normal_grounds.Dirt;
import game.grounds.normal_grounds.Floor;
import game.grounds.consummable_grounds.Puddle;
import game.grounds.normal_grounds.Wall;
import game.grounds.ComputerTerminal;
import game.grounds.spawner_grounds.CraterAlienBug;
import game.grounds.spawner_grounds.CraterSpider;
import game.grounds.spawner_grounds.CraterSusAstro;
import game.grounds.trees.*;
import game.grounds.trees.Inheritree;
import game.grounds.trees.Saplingtree;
import game.grounds.trees.Sprouttree;
import game.grounds.trees.YoungInheritree;
import game.sellables.LargeBolt;
import game.sellables.MetalPipe;
import game.items.foods.Gold;
import game.items.foods.Pickles;
import game.utilities.FancyMessage;
import game.utilities.Map;

/**
 * The main class to start the game.
 * Created by:c
 *
 * @author Adrian Kristanto
 * Modified by:
 *
 */
public class Application {

    public static void main(String[] args) {


        World world = new World(new Display());

        FancyGroundFactory groundFactory = new FancyGroundFactory(new Dirt(),
                new Wall(), new Floor(), new Puddle());




        GameMap gameMap = new GameMap(groundFactory, Map.POLYMORPHIA);
        GameMap staticFactoryMap = new GameMap(groundFactory, Map.STATIC_FACTORY);
        GameMap refactorioMap = new GameMap(groundFactory, Map.REFACTORIO);
        world.addGameMap(gameMap);
        world.addGameMap(staticFactoryMap);
        world.addGameMap(refactorioMap);


        for (String line : FancyMessage.TITLE.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }


        Player player = new Player("Intern", '@', 4);
        world.addPlayer(player, gameMap.at(15, 6));
        player.addBalance(101);

        HashMap<Location, String> polymorphiaTravelMaps = new HashMap<>();
        polymorphiaTravelMaps.put(staticFactoryMap.at(3,3), "The Static Factory");
        polymorphiaTravelMaps.put(refactorioMap.at(15, 6), "Refactorio");

        gameMap.at(15,5).setGround(new ComputerTerminal(polymorphiaTravelMaps));

        HashMap<Location, String> refactorioTravelMaps = new HashMap<>();
        refactorioTravelMaps.put(gameMap.at(15,6), "Polymorphia");
        refactorioTravelMaps.put(staticFactoryMap.at(3,3), "Parking Lot");
        refactorioMap.at(15,5).setGround(new ComputerTerminal(refactorioTravelMaps));

        HashMap<Location, String> parkingLotMaps = new HashMap<>();
        parkingLotMaps.put(gameMap.at(15,6), "Polymorphia");
        parkingLotMaps.put(refactorioMap.at(15,6), "Refactorio");
        staticFactoryMap.at(3,2).setGround(new ComputerTerminal(parkingLotMaps));

        Humanoid humanoid = new Humanoid();

        staticFactoryMap.at(3,7).addActor(humanoid);

        MetalPipe pipe = new MetalPipe();

        gameMap.at(9,12).addItem(pipe);

        gameMap.at(8,7).addItem(new Pickles());

        gameMap.at(4,3).addItem(new Gold());

        CraterSpider craterSpider = new CraterSpider();
        gameMap.at(3,4).setGround(craterSpider);
        CraterAlienBug craterAlienBug = new CraterAlienBug();
        gameMap.at(8,1).setGround(craterAlienBug);
        CraterSusAstro craterSusAstro = new CraterSusAstro();
        gameMap.at(4,6).setGround(craterSusAstro);


        gameMap.at(15,9).addItem(new MetalPipe());
        gameMap.at(16, 10).addItem(new Gold());

        gameMap.at(15,9).addItem(new LargeBolt());
        gameMap.at(15,9).addItem(new Pickles());

        Inheritree inheritree = new Inheritree(new Sprouttree());
        gameMap.at(5, 5).setGround(inheritree);
        Inheritree inheritree2 = new Inheritree(new Sprouttree());
        refactorioMap.at(5,5).setGround(inheritree2);

        world.run();
    }
}

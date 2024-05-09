package game;

import java.util.Arrays;
import java.util.List;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.enemies.AlienBug;
import game.enemies.HuntsmanSpider;
import game.grounds.normal_grounds.Dirt;
import game.grounds.normal_grounds.Floor;
import game.grounds.consummable_grounds.Puddle;
import game.grounds.normal_grounds.Wall;
import game.grounds.spawner_grounds.CraterAlienBug;
import game.grounds.spawner_grounds.CraterSpider;
import game.grounds.spawner_grounds.CraterSusAstro;
import game.items.*;
import game.items.foods.OldInheritreeFruit;
import game.items.foods.Pickles;

/**
 * The main class to start the game.
 * Created by:
 * @author Adrian Kristanto
 * Modified by:
 *
 */
public class Application {

    public static void main(String[] args) {

        World world = new World(new Display());

        FancyGroundFactory groundFactory = new FancyGroundFactory(new Dirt(),
                new Wall(), new Floor(), new Puddle());

        List<String> map = Arrays.asList(
                "...~~~~.........~~~...........",
                "...~~~~.......................",
                "...~~~........................",
                "..............................",
                ".............#####............",
                ".............#___#...........~",
                ".............#___#..........~~",
                ".............##_##.........~~~",
                ".................~~........~~~",
                "................~~~~.......~~~",
                ".............~~~~~~~........~~",
                "......~.....~~~~~~~~.........~",
                ".....~~~...~~~~~~~~~..........",
                ".....~~~~~~~~~~~~~~~~........~",
                ".....~~~~~~~~~~~~~~~~~~~....~~");

        GameMap gameMap = new GameMap(groundFactory, map);
        world.addGameMap(gameMap);

        for (String line : FancyMessage.TITLE.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }

        gameMap.at(7, 9).addActor(new HuntsmanSpider());

        Player player = new Player("Intern", '@', 4);
        world.addPlayer(player, gameMap.at(15, 6));

//        gameMap.at(15,7).addItem(new Pickles());
//        gameMap.at(6,7).addItem(new Pickles());
//        gameMap.at(4,3).addItem(new Pickles());

        gameMap.at(4,3).addItem(new Gold());

//        CraterSpider craterSpider = new CraterSpider();
//        gameMap.at(3,4).setGround(craterSpider);
//        CraterAlienBug craterAlienBug = new CraterAlienBug();
//        gameMap.at(8,1).setGround(craterAlienBug);
//        CraterSusAstro craterSusAstro = new CraterSusAstro();
//        gameMap.at(4,6).setGround(craterSusAstro);
//
//        gameMap.at(15,7).addActor(new AlienBug());
//        gameMap.at(15,7).addItem(new MetalPipe());
//        gameMap.at(15,7).addItem(new OldInheritreeFruit());
//        gameMap.at(15,7).addItem(new LargeBolt());
//        EnergyDrink drink = new EnergyDrink();
//        gameMap.at(16,5).addItem(drink);
//
//        DragonSlayerSword sword = new DragonSlayerSword();
//        gameMap.at(16,5).addItem(sword);
//
//        ComputerTerminal comp = new ComputerTerminal();
//        gameMap.at(15,5).setGround(comp);

        player.addBalance(0);

        world.run();
    }
}

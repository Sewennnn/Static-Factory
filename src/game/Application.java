package game;

import java.util.Arrays;
import java.util.List;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.grounds.normal_grounds.Dirt;
import game.grounds.normal_grounds.Floor;
import game.grounds.consummable_grounds.Puddle;
import game.grounds.normal_grounds.Wall;
import game.items.Gold;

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

//        gameMap.at(7, 9).addActor(new HuntsmanSpider());

//        Item pickles = new Pickles();
//        gameMap.at(8,8).addItem(pickles);
//        gameMap.at(3,4).addItem(pickles);
//        gameMap.at(6,4).addItem(pickles);
//        gameMap.at(3,9).addItem(pickles);

        Item gold = new Gold();
        gameMap.at(8,8).addItem(gold);
        gameMap.at(3,4).addItem(gold);
        gameMap.at(6,4).addItem(gold);
        gameMap.at(3,9).addItem(gold);

        Player player = new Player("Intern", '@', 4);
        world.addPlayer(player, gameMap.at(15, 6));

//        CraterSpider craterSpider = new CraterSpider();
//        gameMap.at(3,4).setGround(craterSpider);
//        CraterAlienBug craterAlienBug = new CraterAlienBug();
//        gameMap.at(8,1).setGround(craterAlienBug);
//        CraterSusAstro craterSusAstro = new CraterSusAstro();
//        gameMap.at(4,6).setGround(craterSusAstro);

        world.run();
    }
}

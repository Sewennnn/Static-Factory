package game;

import java.util.Arrays;
import java.util.List;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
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
import game.grounds.trees.YoungInheritree;
import game.sellables.LargeBolt;
import game.sellables.MetalPipe;
import game.items.foods.Gold;
import game.items.foods.Pickles;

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
                new Wall(), new Floor(), new Puddle(), new ComputerTerminal());

        List<String> map = Arrays.asList(
                "...~~~~.........~~~...........",
                "...~~~~.......................",
                "...~~~........................",
                "..............................",
                ".............#####............",
                ".............#_=_#...........~",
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
        gameMap.at(18,0).addActor(humanoid);
        gameMap.at(9,12).addItem(pipe);
        for (String line : FancyMessage.TITLE.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }


        Player player = new Player("Intern", '@', 4);
        player.addBalance(10000);
        world.addPlayer(player, gameMap.at(15, 6));

        gameMap.at(8,7).addItem(new Pickles());

        gameMap.at(4,3).addItem(new Gold());

        CraterSpider craterSpider = new CraterSpider();
        gameMap.at(3,4).setGround(craterSpider);
        CraterAlienBug craterAlienBug = new CraterAlienBug();
        gameMap.at(8,1).setGround(craterAlienBug);
        CraterSusAstro craterSusAstro = new CraterSusAstro();
        gameMap.at(4,6).setGround(craterSusAstro);


        gameMap.at(15,9).addItem(new MetalPipe());

        gameMap.at(15,9).addItem(new LargeBolt());
        gameMap.at(15,9).addItem(new Pickles());

        Inheritree inheritree = new Inheritree(new Sprouttree());
        gameMap.at(5, 5).setGround(inheritree);

        world.run();
    }
}

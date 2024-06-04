package game.utilities;

import java.util.Arrays;
import java.util.List;

/**
 * A utility class that provides predefined maps for the game.
 * Each map is represented as a list of strings, where each string corresponds to a row in the map.
 * @author Choong Yu Xin
 */

public class Map {

    /**
     * The map for the Polymorphia area.
     * Each string in the list represents a row in the map, with different characters indicating different types of ground.
     */
    public static List<String> POLYMORPHIA =
            Arrays.asList(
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


    /**
     * The map for the parking lot area.
     * Each string in the list represents a row in the map, with different characters indicating different types of ground.
     */
    public static List<String> STATIC_FACTORY =
            Arrays.asList(
                    ".......",
                    ".#####.",
                    ".#___#.",
                    ".#___#.",
                    ".##_##.",
                    ".......",
                    ".......",
                    ".......",
                    ".......",
                    ".......");

    /**
     * The map for the Refactorio area.
     * Each string in the list represents a row in the map, with different characters indicating different types of ground.
     */
    public static List<String> REFACTORIO =
            Arrays.asList(
                    "..........................~~~~",
                    "..........................~~~~",
                    "..........................~~~~",
                    "~..........................~..",
                    "~~...........#####............",
                    "~~~..........#___#............",
                    "~~~..........#___#............",
                    "~~~..........##_##............",
                    "~~~..................~~.......",
                    "~~~~................~~~~......",
                    "~~~~...............~~~~~......",
                    "..~................~~~~.......",
                    "....................~~........",
                    ".............~~...............",
                    "............~~~~..............");
}

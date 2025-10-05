package game;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.DefaultGroundCreator;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.World;
import game.ground.Dirt;
import game.ground.Fire;
import game.ground.TeleDoor;
import game.ground.TeleportationCircle;
import game.inventory.TeleportCube;
import game.mobs.Bear;
import game.mobs.Deer;
import game.mobs.Wolf;
import game.plants.AppleTree;
import game.plants.HazelnutTree;
import game.plants.YewBerryTree;

import java.util.Arrays;
import java.util.List;

/**
 * Class representing the Earth.
 * @author Leonard Bijak Anak Roland Sagah, Jack
 * @version 2.0
 */
public class Earth extends World {
    public Earth(Display display) {
        super(display);
    }

    public void constructWorld() throws Exception {
        DefaultGroundCreator groundCreator = new DefaultGroundCreator();
        groundCreator.registerGround('.', Snow::new);

        // --- FOREST MAP ---
        List<String> forestMapLayout = Arrays.asList(
                "......T.................................",
                "........................................",
                "..Y...A................#................",
                "........................................",
                "........................................",
                "........................................",
                ".............O..........................",
                "........................................",
                "........................................",
                "........................................"
        );
        GameMap forestMap = new GameMap("Forest", groundCreator, '.', 40, 10);
        this.addGameMap(forestMap);
        populateMapFromLayout(forestMap, forestMapLayout);


        // --- PLAINS MAP ---
        List<String> plainsMapLayout = Arrays.asList(
                ".........................",
                ".........................",
                "....#....................",
                ".........................",
                ".........................",
                "................O........",
                ".........................",
                "........................."
        );
        GameMap plainsMap = new GameMap("Plains", groundCreator, '.', 25, 8);
        this.addGameMap(plainsMap);
        populateMapFromLayout(plainsMap, plainsMapLayout);


        // === PLAYER AND MOBS ===
        Player player = new Player("Explorer", 'ඞ', 100);
        this.addPlayer(player, gameMap.at(0, 0));

        gameMap.at(5, 5).setGround(new Tundra(List.of(Bear.class)));
        plains.at(15, 5).setGround(new Tundra(List.of(Wolf.class)));

        gameMap.at(10, 5).setGround(new Cave(List.of(Bear.class, Wolf.class, Deer.class)));
        plains.at(20, 5).setGround(new Cave(List.of(Bear.class, Wolf.class)));

        gameMap.at(25, 5).setGround(new Meadow(List.of(Deer.class)));
        plains.at(30, 5).setGround(new Meadow(List.of(Bear.class, Deer.class)));

        TeleportCube cube = new TeleportCube();
        // Use the CORRECTED coordinate for the cube's destination
        cube.addDestination("Forest Door", forestMap.at(23, 2));
        cube.addDestination("Plains Door", plainsMap.at(4, 2));
        player.addItemToInventory(cube);
    }

    private void populateMapFromLayout(GameMap map, List<String> layout) {
        for (int y = 0; y < layout.size(); y++) {
            String row = layout.get(y);
            for (int x = 0; x < row.length(); x++) {
                Ground ground = null;
                switch (row.charAt(x)) {
                    case 'T': ground = new AppleTree(); break;
                    case 'A': ground = new HazelnutTree(); break;
                    case 'Y': ground = new YewBerryTree(); break;
                    case '#': ground = new TeleDoor(); break;
                    case 'O': ground = new TeleportationCircle(); break;
                }
                if (ground != null) {
                    map.at(x, y).setGround(ground);
                }
            }
        }
    }

    private void setupTeleporters(GameMap forestMap, GameMap plainsMap) {
        // Use the CORRECTED coordinate (23, 2) for the Forest Door
        TeleDoor forestDoor = (TeleDoor) forestMap.at(23, 2).getGround();
        TeleportationCircle forestCircle = (TeleportationCircle) forestMap.at(13, 6).getGround();
        TeleDoor plainsDoor = (TeleDoor) plainsMap.at(4, 2).getGround();
        TeleportationCircle plainsCircle = (TeleportationCircle) plainsMap.at(16, 5).getGround();

        // Link doors using the corrected Forest Door coordinate
        forestDoor.addDestination("Plains Door", plainsMap.at(4, 2));
        forestDoor.addDestination("Forest Circle", forestMap.at(13, 6));
        plainsDoor.addDestination("Forest Door", forestMap.at(23, 2));
        plainsDoor.addDestination("Plains Circle", plainsMap.at(16, 5));

        // Link circles using the corrected Forest Door coordinate
        forestCircle.addDestination("Plains Circle", plainsMap.at(16, 5));
        forestCircle.addDestination("Forest Door", forestMap.at(23, 2));
        plainsCircle.addDestination("Forest Circle", forestMap.at(13, 6));
        plainsCircle.addDestination("Plains Door", plainsMap.at(4, 2));
    }
}
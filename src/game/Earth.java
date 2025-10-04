package game;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.DefaultGroundCreator;
import edu.monash.fit2099.engine.positions.GameMap;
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
        // === GROUND REGISTRATION ===
        DefaultGroundCreator groundCreator = new DefaultGroundCreator();
        groundCreator.registerGround('.', Snow::new);
        groundCreator.registerGround('T', AppleTree::new);
        groundCreator.registerGround('A', HazelnutTree::new);
        groundCreator.registerGround('Y', YewBerryTree::new);
        groundCreator.registerGround('#', TeleDoor::new);
        groundCreator.registerGround('O', TeleportationCircle::new);
        groundCreator.registerGround('^', Fire::new);
        groundCreator.registerGround('+', Dirt::new);

        // === FOREST MAP ===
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
        GameMap forestMap = new GameMap("Forest", groundCreator, forestMapLayout);
        this.addGameMap(forestMap);

        // === PLAINS MAP ===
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
        GameMap plainsMap = new GameMap("Plains", groundCreator, plainsMapLayout);
        this.addGameMap(plainsMap);

        // === PLAYER AND MOBS ===
        Player player = new Player("Explorer", 'ඞ', 100);
        this.addPlayer(player, forestMap.at(1, 1));
        forestMap.addActor(new Wolf(), forestMap.at(2, 4));
        forestMap.addActor(new Deer(), forestMap.at(1, 4));
        forestMap.addActor(new Bear(), forestMap.at(10, 1));

        // === TELEPORTER SETUP ===
        setupTeleporters(forestMap, plainsMap);

        TeleportCube cube = new TeleportCube();
        cube.addDestination("Forest Door", forestMap.at(32, 2));
        cube.addDestination("Plains Door", plainsMap.at(4, 2));
        player.addItemToInventory(cube);
    }

    /**
     * Encapsulates the logic for setting up and linking all teleporters.
     * @param forestMap The first map.
     * @param plainsMap The second map.
     */
    private void setupTeleporters(GameMap forestMap, GameMap plainsMap) {
        TeleDoor forestDoor = (TeleDoor) forestMap.at(32, 2).getGround();
        TeleportationCircle forestCircle = (TeleportationCircle) forestMap.at(13, 6).getGround();
        TeleDoor plainsDoor = (TeleDoor) plainsMap.at(4, 2).getGround();
        TeleportationCircle plainsCircle = (TeleportationCircle) plainsMap.at(17, 5).getGround();

        // Link doors
        forestDoor.addDestination("Plains Door", plainsMap.at(4, 2));
        forestDoor.addDestination("Forest Circle", forestMap.at(13, 6));
        plainsDoor.addDestination("Forest Door", forestMap.at(32, 2));
        plainsDoor.addDestination("Plains Circle", plainsMap.at(17, 5));

        // Link circles
        forestCircle.addDestination("Plains Circle", plainsMap.at(17, 5));
        forestCircle.addDestination("Forest Door", forestMap.at(32, 2));
        plainsCircle.addDestination("Forest Circle", forestMap.at(13, 6));
        plainsCircle.addDestination("Plains Door", plainsMap.at(4, 2));
    }
}

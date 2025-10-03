package game;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.DefaultGroundCreator;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.Spawners.Cave;
import game.Spawners.Meadow;
import game.Spawners.Tundra;
import game.mobs.Bear;
import game.mobs.Deer;
import game.mobs.Wolf;
import game.plants.AppleTree;
import game.plants.HazelnutTree;
import game.plants.YewBerryTree;

import java.util.Arrays;
import java.util.List;

public class Earth extends World {
    public Earth(Display display) {
        super(display);
    }

    public void constructWorld() throws Exception {
        DefaultGroundCreator groundCreator = new DefaultGroundCreator();
        groundCreator.registerGround('.', Snow::new);
        groundCreator.registerGround('T', AppleTree::new);
        groundCreator.registerGround('A', HazelnutTree::new);
        groundCreator.registerGround('Y', YewBerryTree::new);

        List<String> map = Arrays.asList(
                "......T.................................",
                "........................................",
                "..Y...A.................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................"
        );

        GameMap gameMap = new GameMap("Forest", groundCreator, map);
        GameMap plains = new GameMap("Plains", groundCreator, map);

        this.addGameMap(gameMap);

        Player player = new Player("Explorer", 'ඞ', 100);
        this.addPlayer(player, gameMap.at(0, 0));

        gameMap.at(5, 5).setGround(new Tundra(List.of(Bear.class)));
        plains.at(15, 5).setGround(new Tundra(List.of(Wolf.class)));

        gameMap.at(10, 5).setGround(new Cave(List.of(Bear.class, Wolf.class, Deer.class)));
        plains.at(20, 5).setGround(new Cave(List.of(Bear.class, Wolf.class)));

        gameMap.at(25, 5).setGround(new Meadow(List.of(Deer.class)));
        plains.at(30, 5).setGround(new Meadow(List.of(Bear.class, Deer.class)));

    }
}

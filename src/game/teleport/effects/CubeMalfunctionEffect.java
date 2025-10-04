package game.teleport.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import java.util.Random;

/**
 * Teleport effect for the cube, which has a 50% chance to malfunction.
 * @author JAck
 * @version 2.0
 */
public class CubeMalfunctionEffect implements TeleportEffect {
    private final Random random = new Random();

    @Override
    public String apply(Actor actor, Location source, Location destination, GameMap map) {
        if (random.nextBoolean()) { // 50% malfunction chance
            Location randomLocation = getRandomLocation(map);
            map.moveActor(actor, randomLocation);
            return actor + " attempts to teleport, but the cube malfunctions! " + actor + " is sent to a random location.";
        }
        destination.map().moveActor(actor, destination);
        return actor + " successfully teleports.";
    }

    private Location getRandomLocation(GameMap map) {
        while (true) {
            int x = random.nextInt(map.getXRange().max() + 1);
            int y = random.nextInt(map.getYRange().max() + 1);
            Location location = map.at(x, y);
            if (location.canActorEnter(null)) {
                return location;
            }
        }
    }
}
package game.teleport.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.ground.Fire;
import game.teleport.effects.TeleportEffect;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Teleport effect that starts a fire at a random spot near the source.
 * @author Jack
 * @version 2.0
 */
public class    BurnSourceEffect implements TeleportEffect {
    private final Random random = new Random();

    @Override
    public String apply(Actor actor, Location source, Location destination, GameMap map) {
        destination.map().moveActor(actor, destination);
        List<Location> exits = new ArrayList<>();
        for (Exit exit : source.getExits()) {
            exits.add(exit.getDestination());
        }
        if (!exits.isEmpty()) {
            exits.get(random.nextInt(exits.size())).setGround(new Fire());
        }
        return ". A fire starts at the source!";
    }
}
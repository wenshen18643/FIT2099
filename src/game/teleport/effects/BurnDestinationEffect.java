package game.teleport.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.ground.Fire;

/**
 * Teleport effect that burns the area surrounding the destination.
 * @author Jack
 * @version 2.0
 */
public class BurnDestinationEffect implements TeleportEffect {
    @Override
    public String apply(Actor actor, Location source, Location destination, GameMap map) {
        destination.map().moveActor(actor, destination);
        for (Exit exit : destination.getExits()) {
            exit.getDestination().setGround(new Fire());
        }
        return ". The destination is engulfed in flames!";
    }
}
package game.teleport.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * A strategy interface for defining side effects of teleportation.
 * @author Jack
 * @version 2.0
 */
public interface TeleportEffect {
    /**
     * Executes the teleport and its associated side effect.
     * @param actor The actor who is teleporting.
     * @param source The starting location.
     * @param destination The target location.
     * @param map The map the actor is currently on.
     * @return A string describing the outcome of the teleport.
     */
    String apply(Actor actor, Location source, Location destination, GameMap map);
}
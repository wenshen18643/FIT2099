package game.plants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Interface for items that can be consumed by actors.
 * Implementing classes define how they are consumed and the effects on the actor.
 */
public interface Consumable {

    /**
     * Defines how the consumable is consumed by the given actor.
     *
     * @param actor The actor consuming the item
     * @param map The game map where the consumption occurs
     * @return A description of the consumption outcome
     */
    public String ConsumedBy(Actor actor, GameMap map);
}

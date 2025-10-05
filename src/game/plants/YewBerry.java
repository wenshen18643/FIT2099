package game.plants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.positions.GameMap;

import static edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation.INCREASE;

/**
 * Represents Yew Berries, a food item that is poisonous.
 * Consuming it causes the actor to become unconscious (game over).
 */
public class YewBerry extends Fruit {

    /**
     * Constructor for Yew Berries.
     * Initializes the item with a name, display character, and portability.
     */
    public YewBerry() {
        super("Yew Berries", 'x', false);
    }

    /**
     * Applies the consumption effect of Yew Berries.
     * Causes the actor to become unconscious.
     *
     * @param actor the actor consuming the berries
     * @param map   the game map
     * @return a string describing the consumption result
     */
    @Override
    protected String applyConsumptionEffects(Actor actor, GameMap map) {
        actor.unconscious(map);
        return actor + " ate a yew berry. Game Over";
    }
}

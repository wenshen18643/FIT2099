
package game.plants;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.Player;

import static edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation.INCREASE;
/**
 * Represents an Apple item that can be consumed by actors.
 * Eating an apple increases the actor's health and hydration.
 */
public class Apple extends Fruit {
    /**
     * Constructor.
     * Initializes an Apple with name, display character, and consumable status.
     */
    public Apple() {
        super("Apple", 'a', false);
    }
    /**
     * Applies the effects of consuming the apple.
     * Increases health by 3 and hydration by 2.
     *
     * @param actor The actor consuming the apple
     * @param map The game map where the consumption occurs
     * @return A description of the consumption outcome
     */
    @Override
    protected String applyConsumptionEffects(Actor actor, GameMap map) {
        actor.modifyAttribute(BaseAttributes.HEALTH, INCREASE, 3);
        ((Player) actor).increaseHydration(3);
        return actor + " ate an apple. Recovered 3 HP and 2 Hydration";
    }
}
package game.plants;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;


import static edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation.INCREASE;

/**
 * Represents a Hazelnut item that can be consumed by actors.
 * Eating a hazelnut increases the actor's maximum health by 1.
 */
public class Hazelnut extends Fruit {

    /**
     * Constructor.
     * Initializes a Hazelnut with name, display character, and consumable status.
     */
    public Hazelnut() {
        super("Hazelnut", 'n', false);
    }

    /**
     * Applies the effects of consuming the hazelnut.
     * Increases the actor's maximum health by 1.
     *
     * @param actor The actor consuming the hazelnut
     * @param map The game map where the consumption occurs
     * @return A description of the consumption outcome
     */
    @Override
    protected String applyConsumptionEffects(Actor actor, GameMap map) {
        actor.modifyStatsMaximum(BaseAttributes.HEALTH, INCREASE, 1);
        return actor + " ate a hazelnut. Increase max HP by 1";
    }
}


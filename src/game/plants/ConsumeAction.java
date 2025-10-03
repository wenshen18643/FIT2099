package game.plants;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;


/**
 * Represents an action where an actor consumes a consumable item.
 */
public class ConsumeAction extends Action {

    private Consumable consumables;

    /**
     * Constructor for ConsumeAction.
     *
     * @param consumables the consumable item to be consumed
     */
    public ConsumeAction(Consumable consumables){
        this.consumables = consumables;
    }

    /**
     * Executes the consume action.
     *
     * @param actor the actor consuming the item
     * @param map   the game map
     * @return a description of the consumption result
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return consumables.ConsumedBy(actor,map);
    }

    /**
     * Provides a description for the menu.
     *
     * @param actor the actor performing the action
     * @return a string describing the consume action
     */
    @Override
    public String menuDescription(Actor actor) {
        return consumables + " can be consumed";
    }
}

package game.plants;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Player;

/**
 * An action that allows a player to consume food items with various effects.
 * Different items provide different benefits or penalties when consumed.
 *
 * @author Leonard Bijak Anak Roland Sagah
 * @version 1.0
 */
public class ConsumeAction extends Action {
    private final Item item;

    /**
     * Constructor for ConsumeAction class
     * @param item item to be consumed
     */
    public ConsumeAction(Item item) {
        this.item = item;
    }

    /**
     * Executes the consumption action, applying the item's effects to the player.
     * Removes the item from the player's inventory after consumption.
     * @param actor the actor attempting to consume the item (must be a Player)
     * @param map the game map where the action is taking place
     * @return a description of the consumption result, including specific effects
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        if (actor instanceof Player player) {
            if (item instanceof Consumable consumable) {
                consumable.consume(player);
                actor.removeItemFromInventory(item);
                if (item instanceof YewBerry) {
                    return actor + " consumes " + item + " and falls unconscious";
                } else if (item instanceof Apple) {
                    return actor + " consumes " + item + " and restores 3 health and 2 hydration";
                } else if (item instanceof Hazelnut) {
                    return actor + " consumes " + item + " and increases maximum health by 1";
                }
            }
        }
        return "Nothing happens.";
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " eats the " + item;
    }
}


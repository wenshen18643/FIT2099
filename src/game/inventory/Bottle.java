package game.inventory;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Bottle item that allows the player to drink water
 * @author Leonard Bijak Anak Roland Sagah
 * @version 1.0
 */
public class Bottle extends Item {
    private int uses;

    /**
     * Constructor
     */
    public Bottle() {
        super("Bottle", 'o', true);
        this.uses = 5; // Starts with 5 uses
    }

    /**
     * List of allowable actions when the bottle is carried
     * @param owner the actor that owns the item
     * @param map the map where the actor is performing the action on
     * @return an ActionList containing the drink action
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = new ActionList();

        if (uses > 0) {
            actions.add(new DrinkAction(this));
        }

        return actions;
    }

    /**
     * Drink from the bottle
     * @return true if successful, false if no uses remaining
     */
    public boolean drink() {
        if (uses > 0) {
            uses--;
            return true;
        }
        return false;
    }

    /**
     * Get the number of remaining uses
     * @return the number of remaining uses
     */
    public int getUses() {
        return uses;
    }

    /**
     * Custom toString to show remaining uses
     * @return string representation of the bottle
     */
    @Override
    public String toString() {
        return super.toString();
    }
}
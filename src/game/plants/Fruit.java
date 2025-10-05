package game.plants;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.items.PickUpAction;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;


/**
 * Abstract class representing food items in the game.
 * Food items can be consumed by actors and can also be used to feed tamable animals.
 */
public abstract class Fruit extends Item implements Consumable {

    private String name;

    /**
     * Constructor for Food.
     *
     * @param name        the name of the food item
     * @param displayChar the character representing the food item on the ground
     * @param portable    true if the item can be picked up
     */
    public Fruit(String name, char displayChar, boolean portable) {
        super(name, displayChar, false);
        this.name = name;
    }

    /**
     * Returns allowable actions for this item at a location.
     * Typically includes picking it up.
     *
     * @param location the location of the item
     * @return a list of allowable actions at the location
     */
    @Override
    public ActionList allowableActions(Location location) {
        ActionList actions = new ActionList();
        actions.add(new PickUpAction(this));
        return actions;
    }

    /**
     * Returns allowable actions for this item in an actor's inventory.
     * Includes consuming the item and feeding nearby tamable actors.
     *
     * @param owner the actor owning this item
     * @param map   the game map
     * @return a list of allowable actions for the owner
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = new ActionList();
        System.out.println(owner + "'s inventory:");

        for (Item item : owner.getItemInventory()) {
            System.out.println(" - " + item.getDisplayChar() + " " + item);
        }

        actions.add(new ConsumeAction(this));
        return actions;
    }

    /**
     * Called when an actor consumes this food item.
     * Removes the item from inventory and applies consumption effects.
     *
     * @param actor the actor consuming the food
     * @param map   the game map
     * @return a description of the consumption effects
     */
    @Override
    public String ConsumedBy(Actor actor, GameMap map) {
        actor.removeItemFromInventory(this);
        return applyConsumptionEffects(actor, map);
    }

    /**
     * Abstract method to apply specific effects when the food is consumed.
     *
     * @param actor the actor consuming the food
     * @param map   the game map
     * @return a description of the effect
     */
    protected abstract String applyConsumptionEffects(Actor actor, GameMap map);

    /**
     * Returns the name of the food item.
     *
     * @return the food item's name
     */
    public String getName() {
        return name;
    }
}

package game.mobs;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actors.Actor;
import game.Player;

/**
 * An action that allows a player to tame an animal using food items.
 * When executed, the animal becomes tamed and loyal to the player,
 * and the food item is consumed in the process.
 *
 * @author Leonard Bijak Anak Roland Sagah
 * @version 1.0
 */
public class TameAction extends Action {
    private final Animal animal;
    private final Item food;

    /**
     * Constructs a new TameAction for the specified animal using the given food item.
     *
     * @param animal the animal to be tamed
     * @param food the food item used for taming (must be a valid taming item like Fruit)
     */
    public TameAction(Animal animal, Item food) {
        this.animal = animal;
        this.food = food;
    }

    /**
     * Executes the taming action, making the animal loyal to the player.
     * Removes the food item from the player's inventory and tames the animal.
     * Only players can execute this action successfully.
     *
     * @param actor the actor attempting to tame the animal (must be a Player)
     * @param map the game map where the action is taking place
     * @return a description of the action result, including success or failure
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        if (actor instanceof Player player) {
            player.removeItemFromInventory(food);
            animal.tame(player);
            return actor + " tamed " + animal;
        }
        return "Nothing happens.";
    }

    @Override
    public String menuDescription(Actor actor) {
        return "Tame " + animal + " using " + food;
    }
}

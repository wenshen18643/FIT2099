package game.inventory;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.Player;

import java.util.Random;

/**
 * Bedroll item that allows the player to sleep
 * @author Leonard Bijak Anak Roland Sagah
 * @version 1.0
 */
public class Bedroll extends Item {
    private final Random random = new Random();
    private boolean isDropped = false;

    /**
     * Constructor
     */
    public Bedroll() {
        super("Bedroll", '=', true);
    }

    /**
     * Inform the bedroll of the passage of time when on the ground
     * @param currentLocation The location of the ground on which we lie.
     */
    @Override
    public void tick(Location currentLocation) {
        // When dropped on ground, allow sleep action
        if (!isDropped) {
            isDropped = true;
        }
    }

    /**
     * List of allowable actions when the bedroll is on the ground
     * @param location the location of the ground on which the item lies
     * @return an ActionList containing the sleep action
     */
    @Override
    public ActionList allowableActions(Location location) {
        ActionList actions = new ActionList();

        // Only allow sleep action if bedroll is on the ground
        if (isDropped && location.containsAnActor() && location.getActor() instanceof Player) {
            actions.add(new SleepAction(this));
        }

        return actions;
    }

    /**
     * Get the number of sleep turns (random between 6-10)
     * @return number of turns to sleep
     */
    public int getSleepTurns() {
        return random.nextInt(5) + 6; // Random between 6-10 turns
    }

    /**
     * Reset the dropped state (when picked up)
     */
    public void resetDroppedState() {
        isDropped = false;
    }
}
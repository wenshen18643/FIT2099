package game.mobs;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.plants.Consumable;
import game.plants.ConsumeAction;

import java.util.List;
/**
 * Behaviour that allows an actor to scavenge nearby locations for consumable items.
 */
public class ScavengeBehaviour implements Behaviour {

    /**
     * Generates an action for the actor to consume a nearby consumable item.
     *
     * @param actor the actor performing the behaviour
     * @param map   the game map
     * @return a ConsumeAction if a consumable item is found nearby, null otherwise
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        // Get actor's current location
        Location currentLocation = map.locationOf(actor);

        // Scan nearby locations (say, 2 tiles radius)
        List<Location> nearby = currentLocation.getNearbyLocations(2);

        for (Location loc : nearby) {
            // If the location has an item
            if (!loc.getItems().isEmpty()) {
                for (Item item : loc.getItems()) {
                    // You could add a filter: e.g., only Food items
                    if (item instanceof Consumable) {
                        // Return an action to pick it up
                        loc.removeItem((Item) item);
                        return new ConsumeAction((Consumable) item);
                    }
                }
            }
        }
        return null; // nothing to scavenge
    }
}

package game.teleport;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.TeleportAction;
import game.teleport.effects.TeleportEffect;
import java.util.HashMap;
import java.util.Map;

/**
 * A manager for handling teleportation destinations.
 * @author Jack
 * @version 2.0
 */
public class DestinationManager {
    private final Map<String, Location> destinations = new HashMap<>();

    /**
     * Adds a new destination.
     * @param description A description for the destination (e.g., "Plains Door").
     * @param location The target location.
     */
    public void addDestination(String description, Location location) {
        this.destinations.put(description, location);
    }

    /**
     * Generates a list of TeleportActions for all registered destinations.
     * @param effect The side effect to apply upon teleportation.
     * @return An ActionList containing configured TeleportActions.
     */
    public ActionList getTeleportActions(TeleportEffect effect) {
        ActionList actions = new ActionList();
        for (Map.Entry<String, Location> entry : destinations.entrySet()) {
            actions.add(new TeleportAction(entry.getValue(), entry.getKey(), effect));
        }
        return actions;
    }
}
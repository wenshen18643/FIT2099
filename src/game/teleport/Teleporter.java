package game.teleport;

import edu.monash.fit2099.engine.actions.ActionList;

/**
 * An interface for objects that can teleport actors.
 * @author Jack
 * @version 2.0
 */
public interface Teleporter {
    /**
     * Gets the list of teleport actions this teleporter can perform.
     * @return An ActionList containing TeleportActions.
     */
    ActionList getTeleportActions();
}
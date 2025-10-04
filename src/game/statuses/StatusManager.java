package game.statuses;

import edu.monash.fit2099.engine.actors.Actor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Manages all active status effects for an actor.
 * @author Jack
 * @version 2.0
 */
public class StatusManager {
    private final List<StatusEffect> activeEffects = new ArrayList<>();

    /**
     * Adds a new status effect to the manager.
     * @param effect The status effect to add.
     */
    public void add(StatusEffect effect) {
        activeEffects.add(effect);
    }

    /**
     * Processes all active status effects for a single turn.
     * @param owner The actor who owns this status manager.
     * @return A string containing all messages from the status effects this turn.
     */
    public String processEffects(Actor owner) {
        StringBuilder results = new StringBuilder();
        Iterator<StatusEffect> iterator = activeEffects.iterator();
        while (iterator.hasNext()) {
            StatusEffect effect = iterator.next();
            String result = effect.tick(owner);
            if (!result.isEmpty()) {
                results.append(result).append(System.lineSeparator());
            }
            if (effect.isExpired()) {
                iterator.remove();
            }
        }
        return results.toString().trim();
    }
}
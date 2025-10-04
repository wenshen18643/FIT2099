package game.statuses;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * An interface for status effects that can be applied to an actor over time.
 * @author Gemini
 * @version 2.0
 */
public interface StatusEffect {
    /**
     * Applies the effect for one turn.
     * @param owner The actor afflicted by the status.
     * @return A string describing the effect of the tick.
     */
    String tick(Actor owner);

    /**
     * Checks if the effect has expired.
     * @return true if the effect is over, false otherwise.
     */
    boolean isExpired();
}
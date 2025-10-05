package game.statuses;

/**
 * An interface for actors that can be set on fire.
 * @author Jack
 * @version 2.0
 */
public interface Burnable {
    /**
     * Adds a status effect to the actor.
     * @param effect The status effect to apply.
     */
    void addStatusEffect(StatusEffect effect);
}
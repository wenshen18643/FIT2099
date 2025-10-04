package game.statuses;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * A status effect that represents an actor being on fire, dealing damage over time.
 * @author Jack
 * @version 2.0
 */
public class BurningStatus implements StatusEffect {
    private int turnsRemaining = 5;
    private final int damagePerTurn = 5;

    @Override
    public String tick(Actor owner) {
        if (!isExpired()) {
            owner.hurt(damagePerTurn);
            turnsRemaining--;
            return owner + " is burned for " + damagePerTurn + " damage. (" + turnsRemaining + " turns remaining)";
        }
        return "";
    }

    @Override
    public boolean isExpired() {
        return turnsRemaining <= 0;
    }
}
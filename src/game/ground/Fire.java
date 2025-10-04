package game.ground;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.statuses.Burnable;
import game.statuses.BurningStatus;

/**
 * A class representing fire on the ground.
 * Fire damages actors, lasts for a few turns, and then becomes dirt.
 * @author Jack
 * @version 2.0
 */
public class Fire extends Ground {
    private int turnsRemaining;

    /**
     * Constructor.
     */
    public Fire() {
        super('^', "Fire");
        this.turnsRemaining = 3; // Fire lasts for 3 turns
    }

    /**
     * Called once per turn. Manages the fire's lifespan and applies
     * burning effects to any actor standing on it.
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        super.tick(location);

        // Apply burning effect to any actor standing on the fire
        if (location.containsAnActor()) {
            Actor actor = location.getActor();
            if (actor instanceof Burnable) {
                ((Burnable) actor).addStatusEffect(new BurningStatus());
            }
        }

        // Countdown the fire's lifespan
        turnsRemaining--;
        if (turnsRemaining <= 0) {
            location.setGround(new Dirt());
        }
    }
}
package game.ground;

import edu.monash.fit2099.engine.positions.Ground;

/**
 * A class representing dirt on the ground.
 * Fire will turn into this after it burns out.
 * @author Jack
 * @version 2.0
 */
public class Dirt extends Ground {
    /**
     * Constructor.
     */
    public Dirt() {
        super('+', "Dirt");
    }
}
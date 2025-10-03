package game.plants;

import edu.monash.fit2099.engine.items.Item;

/**
 * Base class for all fruit items.
 * Can optionally be picked up by animals or consumed by players.
 * @author Leonard Bijak Anak Roland Sagah
 * @version 1.0
 */
public abstract class Fruit extends Item {

    /**
     * constructor for fruit class
     * @param name name of the fruit
     * @param displayChar the character that represents the fruit on the floor
     */
    public Fruit(String name, char displayChar) {
        super(name, displayChar, true); // true = fruit is portable
    }
}

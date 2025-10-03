package game.plants;

import game.Player;

/**
 * Represents an apple that drops from the wild apple tree
 * @author Leonard Bijak Anak Roland Sagah
 * @version 1.0
 */
public class Apple extends Fruit implements Consumable {
    public Apple() {
        super("apple", 'a');
    }

    /**
     * The effects the fruit gives when it is eaten.
     * @param player the player consuming the fruit
     */
    @Override
    public void consume(Player player) {
        player.heal(3);
        player.increaseHydration(2);
    }
}

package game.plants;

import game.Player;

/**
 * Represents a hazelnut that drops from the hazelnut tree
 * @author Leonard Bijak Anak Roland Sagah
 * @version 1.0
 */
public class Hazelnut extends Fruit implements Consumable {
    public Hazelnut() {
        super("hazelnut", 'n');
    }

    /**
     * The effects the fruit gives when it is eaten.
     * @param player the player consuming the fruit
     */
    @Override
    public void consume(Player player) {
        player.increaseMaxHP(1);
    }
}

package game.plants;

import game.Player;

/**
 * Represents a yew berry that drops from the yew berry tree
 * @author Leonard Bijak Anak Roland Sagah
 * @version 1.0
 */
public class YewBerry extends Fruit implements Consumable {
    public YewBerry() {
        super("yew berry", 'x');
    }

    /**
     * The effects the fruit gives when it is eaten.
     * @param player the player consuming the fruit
     */
    @Override
    public void consume(Player player) {
        player.hurt(Integer.MAX_VALUE);
    }
}

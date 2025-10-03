package game.plants;

import java.util.Optional;
import edu.monash.fit2099.engine.items.Item;

/**
 * Yew berry Tree that is found in the world
 * @author Leonard Bijak Anak Roland Sagah
 * @version 1.0
 */
public class YewBerryTree extends Tree{
    public YewBerryTree() {
        super("Yew Berry Tree", 'Y', 5);
    }

    /**
     * Create the item to drop when the tree ticks
     */
    @Override
    protected Optional<Item> createItem() {
        return Optional.of(new YewBerry());
    }
}

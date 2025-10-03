package game.plants;

import edu.monash.fit2099.engine.items.Item;
import java.util.Optional;

/**
 * Apple Tree that is found in the world
 * @author Leonard Bijak Anak Roland Sagah
 * @version 1.0
 */
public class AppleTree extends Tree {
    public AppleTree() {
        super("Apple Tree", 'T', 3);
    }

    /**
     * Create the item to drop when the tree ticks
     */
    @Override
    protected Optional<Item> createItem() {
        return Optional.of(new Apple());
    }
}

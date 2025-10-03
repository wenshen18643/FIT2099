package game.plants;

import edu.monash.fit2099.engine.items.Item;
import java.util.Optional;

/**
 * Hazelnut Tree that is found in the world
 * @author Leonard Bijak Anak Roland Sagah
 * @version 1.0
 */
public class HazelnutTree extends Tree {
    public HazelnutTree() {
        super("Hazelnut Tree", 'A', 10);
    }

    /**
     * Create the item to drop when the tree ticks
     */
    @Override
    protected Optional<Item> createItem() {
        return Optional.of(new Hazelnut());
    }
}

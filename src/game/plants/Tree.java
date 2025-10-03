package game.plants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

/**
 * An abstract class that represents all trees that can be found around the world
 * @author Leonard Bijak Anak Roland Sagah
 * @version 1.0
 */
public abstract class Tree extends Ground {
    private Random random = new Random();
    private int turnCounter = 0;
    private final int dropInterval;

    /**
     * Constructor for Tree class
     * @param name name of the tree
     * @param displayChar character to represent the tree on the map
     * @param dropInterval how often the tree drops a fruit
     */
    public Tree(String name, char displayChar, int dropInterval) {
        super(displayChar, name);
        this.dropInterval = dropInterval;
    }

    /**
     * Tree grows and may drop items each turn
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        turnCounter++;

        if (turnCounter % dropInterval == 0) {
            dropItemAround(location);
        }
    }

    /**
     * stops all entities from walking on the space where the tree is
     * @param actor the Actor to check
     * @return false as they cannot walk on the tree
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return false; // No one can walk on trees
    }

    /**
     * Drop item on a random adjacent ground tile
     */
    protected void dropItemAround(Location treeLocation) {
        List<Location> validLocations = new ArrayList<>();

        // Get all adjacent locations that can hold items
        for (Exit exit : treeLocation.getExits()) {
            Location adjacentLocation = exit.getDestination();
            // Check if this is a valid ground tile (not another tree, etc.)
            if (isValidDropLocation(adjacentLocation)) {
                validLocations.add(adjacentLocation);
            }
        }

        // Drop item on a random valid adjacent location
        if (!validLocations.isEmpty()) {
            Location dropLocation = validLocations.get(random.nextInt(validLocations.size()));
            createItem().ifPresent(dropLocation::addItem);
        }
    }

    /**
     * Check if a location is valid for dropping items
     */
    protected boolean isValidDropLocation(Location location) {
        // Don't drop on other trees or impassable terrain
        return !(location.getGround() instanceof Tree) &&
                location.getGround().canActorEnter(null);
    }

    /**
     * Create the item to drop
     */
    protected abstract Optional<Item> createItem();
}



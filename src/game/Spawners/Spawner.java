package game.Spawners;

import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.mobs.Animal;
import game.plants.Tree;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Abstract base class representing a spawner tile in the game world.
 * <p>
 * A Spawner periodically creates new {@link Animal} instances near its location
 * based on a configurable {@link SpawnCondition}. Subclasses may override
 * {@link #applySpawnModifiers(Animal)} to customize spawned animals.
 * </p>
 *
 * <p>Spawners are not enterable by actors and typically represent environmental
 * features (e.g. nests, dens, burrows) responsible for producing wildlife.</p>
 *
 * @author Lum Wen-Shen
 * @version 1.0
 */
public abstract class Spawner extends Ground {

    /** Random number generator used to pick animals and spawn positions. */
    private final Random rand = new Random();

    /** List of possible animal classes that this spawner can create. */
    private final List<Class<? extends Animal>> possibleAnimals;

    /** Condition determining when a new spawn should occur. */
    private final SpawnCondition spawnCondition;

    /** Number of turns that have passed since the spawner was created. */
    private int turns = 0;

    /**
     * Constructs a new Spawner.
     *
     * @param displayChar the character used to represent this spawner on the map
     * @param name the name of this spawner
     * @param possibleAnimals a list of animal classes that can be spawned
     * @param spawnCondition a condition controlling when spawning occurs
     */
    public Spawner(char displayChar, String name,
                   List<Class<? extends Animal>> possibleAnimals,
                   SpawnCondition spawnCondition) {
        super(displayChar, name);
        this.possibleAnimals = possibleAnimals;
        this.spawnCondition = spawnCondition;
    }

    /**
     * Returns the number of turns that have passed since creation.
     *
     * @return the current turn count
     */
    public int getTurns() {
        return turns;
    }

    /**
     * Called once per game tick.
     * <p>Increments the internal turn counter and attempts to spawn an animal.</p>
     *
     * @param location the location of this spawner on the map
     */
    @Override
    public void tick(Location location) {
        this.turns++;
        spawn(location);
    }

    /**
     * Attempts to spawn an animal at or near the given location
     * if the {@link SpawnCondition} allows spawning on the current turn.
     * <p>
     * A random animal class from {@code possibleAnimals} is instantiated and placed
     * in a nearby valid location. Spawning may fail if no suitable location exists.
     * </p>
     *
     * @param location the current location of the spawner
     */
    public void spawn(Location location) {
        if (spawnCondition.canSpawn(turns)) {
            Location dropLocation = findLocation(location);
            if (dropLocation != null) {
                try {
                    // Select a random animal class and instantiate it
                    Class<? extends Animal> clazz = possibleAnimals.get(rand.nextInt(possibleAnimals.size()));
                    Animal animal = clazz.getDeclaredConstructor().newInstance();

                    // Allow subclasses to modify the spawned animal (e.g., buff stats)
                    applySpawnModifiers(animal);

                    // Add the animal to the map
                    location.map().addActor(animal, location.map().at(dropLocation.x(), dropLocation.y()));
                } catch (ReflectiveOperationException | GameEngineException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    /**
     * Finds a valid location within one tile of the spawner for an animal to appear.
     * <p>
     * Locations are filtered to exclude tiles that contain another actor,
     * are occupied by a {@link Tree}, or are impassable to actors.
     * </p>
     *
     * @param location the current spawner location
     * @return a valid nearby location, or the original location if none are suitable
     */
    private Location findLocation(Location location) {
        List<Location> dropCandidates = new ArrayList<>(location.getNearbyLocations(1));
        dropCandidates.add(location);

        dropCandidates.removeIf(loc ->
                loc.containsAnActor() || loc.getGround() instanceof Tree || !loc.getGround().canActorEnter(null)
        );

        if (!dropCandidates.isEmpty()) {
            return dropCandidates.get(rand.nextInt(dropCandidates.size()));
        }
        return location;
    }

    /**
     * Prevents actors from entering this spawner tile.
     *
     * @param actor the actor attempting to enter
     * @return false, as spawners cannot be entered
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }

    /**
     * Hook method for subclasses to modify animals immediately after spawning.
     * <p>
     * Default implementation does nothing, but subclasses can override this
     * to apply specific effects (e.g., boost attributes or assign abilities).
     * </p>
     *
     * @param animal the newly spawned animal to modify
     */
    protected void applySpawnModifiers(Animal animal) {
        // default: do nothing
    }
}

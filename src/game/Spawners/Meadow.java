package game.Spawners;

import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import game.mobs.Animal;
import game.mobs.ScavengeBehaviour;

import java.util.List;
import java.util.Random;

/**
 * A spawner that represents a meadow area where animals can appear.
 * Animals have a 50% chance to spawn every 7 turns.
 */
public class Meadow extends Spawner {

    /**
     * Creates a new Meadow spawner.
     *
     * @param possibleAnimals list of animal types that can spawn in this meadow
     */
    public Meadow(List<Class<? extends Animal>> possibleAnimals) {
        super('w', "meadows", possibleAnimals, turns -> new Random().nextInt(2) == 0 && turns % 7 == 0);
    }

    /**
     * Adds a scavenge behaviour to the spawned animal.
     *
     * @param animal the spawned animal
     */
    @Override
    protected void applySpawnModifiers(Animal animal) {
        animal.addBehaviour(2, new ScavengeBehaviour());
    }
}

package game.Spawners;

import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import game.mobs.Animal;
import java.util.List;
import java.util.Random;

/**
 * A spawner that represents a tundra area where animals can appear.
 * Animals have a 5% chance to spawn each turn.
 * Spawned animals gain extra health but lose warmth.
 *
 * @author Lum Wen-Shen
 * @version 1.0
 */
public class Tundra extends Spawner {

    /**
     * Creates a new Tundra spawner.
     *
     * @param possibleAnimals list of animal types that can spawn in this tundra
     */
    public Tundra(List<Class<? extends Animal>> possibleAnimals) {
        super('_', "Tundra", possibleAnimals, turns -> new Random().nextInt(100) < 5);
    }

    /**
     * Increases the spawned animal's health and removes warmth.
     *
     * @param animal the spawned animal
     */
    @Override
    protected void applySpawnModifiers(Animal animal) {
        animal.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.INCREASE, 10);
        animal.setHasWarmth(false);
    }
}

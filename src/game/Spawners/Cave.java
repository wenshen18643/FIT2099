package game.Spawners;

import game.mobs.Animal;
import java.util.List;

/**
 * A spawner that represents a cave area where animals can appear.
 * Animals spawn every 5 turns.
 *
 * author Lum Wen-Shen
 * version 1.0
 */
public class Cave extends Spawner {

    /**
     * Creates a new Cave spawner.
     *
     * @param possibleAnimals list of animal types that can spawn in this cave
     */
    public Cave(List<Class<? extends Animal>> possibleAnimals) {
        super('C', "Cave", possibleAnimals, turns -> turns % 5 == 0);
    }
}

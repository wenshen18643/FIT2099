package game.Spawners;

/**
 * Represents a condition that determines whether a Spawner is allowed to spawn an animal on a given turn.
 * Implementations of this interface define the specific logic used to decide
 * if spawning should occur — for example, every N turns, or based on a random chance.
 *
 *
 * <p>This interface promotes flexibility by allowing different spawning
 * behaviors to be easily applied to various Spawner subclasses.
 *
 * @author Lum Wen-Shen
 * @version 1.0
 */
public interface SpawnCondition {

    /**
     * Checks whether spawning is allowed based on the number of turns passed.
     *
     * @param turns the number of turns that have elapsed since the spawner was created
     * @return true if spawning should occur this turn,false otherwise
     */
    boolean canSpawn(int turns);
}

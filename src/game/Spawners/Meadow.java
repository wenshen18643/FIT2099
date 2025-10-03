
package game.Spawners;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import game.mobs.Animal;
import game.mobs.ScavengeBehaviour;

import java.util.List;
import java.util.Random;
public class Meadow extends Spawner {
    public Meadow(List<Class<? extends Animal>> possibleAnimals) {
        super('w', "meadows", possibleAnimals, turns -> new Random().nextInt(2) == 0 && turns % 7 ==0);
    }
    @Override
    protected void applySpawnModifiers(Animal animal) {
        animal.addBehaviour(2,new ScavengeBehaviour());
    }
}

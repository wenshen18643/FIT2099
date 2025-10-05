package game.Spawners;

import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import game.mobs.Animal;

import java.util.List;
import java.util.Random;

public class Tundra extends Spawner {
    public Tundra(List<Class<? extends Animal>> possibleAnimals) {
        super('_', "Tundra", possibleAnimals, turns -> new Random().nextInt(100) < 5);
    }

    @Override
    protected void applySpawnModifiers(Animal animal) {
        animal.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.INCREASE,10);
        animal.setHasWarmth(false);
    }
}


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

public abstract class Spawner extends Ground {
    private final Random rand = new Random();
    private final List<Class<? extends Animal>> possibleAnimals; // store classes
    private final SpawnCondition spawnCondition;
    private int turns = 0;

    public Spawner(char displayChar, String name,
                   List<Class<? extends Animal>> possibleAnimals,
                   SpawnCondition spawnCondition) {
        super(displayChar, name);
        this.possibleAnimals = possibleAnimals;
        this.spawnCondition = spawnCondition;
    }

    public int getTurns() {
        return turns;
    }

    @Override
    public void tick(Location location){
        this.turns++;
        spawn(location);
    }

    public void spawn(Location location){
        if (spawnCondition.canSpawn(turns)) {
            Location dropLocation = findLocation(location);
            if (dropLocation != null) {
                try {
                    // Pick a random class and make a new instance
                    Class<? extends Animal> clazz = possibleAnimals.get(rand.nextInt(possibleAnimals.size()));
                    Animal animal = clazz.getDeclaredConstructor().newInstance();

                    applySpawnModifiers(animal); // let subclasses modify
                    location.map().addActor(animal, location.map().at(dropLocation.x(), dropLocation.y()));
                } catch (ReflectiveOperationException | GameEngineException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    private Location findLocation(Location location){
        List<Location> dropCandidates = new ArrayList<>(location.getNearbyLocations(1));
        dropCandidates.add(location);

        dropCandidates.removeIf(loc ->
                loc.containsAnActor() ||
                        loc.getGround() instanceof Tree ||
                        !loc.getGround().canActorEnter(null)
        );

        if (!dropCandidates.isEmpty()) {
            return dropCandidates.get(rand.nextInt(dropCandidates.size()));
        }
        return location;
    }

    @Override
    public boolean canActorEnter(Actor actor) {
        return false; // spawners are just terrain
    }

    protected void applySpawnModifiers(Animal animal) {
        // default: do nothing
    }
}


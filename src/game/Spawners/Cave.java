package game.Spawners;


import game.mobs.Animal;

import java.util.List;

public class Cave extends Spawner {
    /**
     * Constructor.
     *
     */
    public Cave(List<Class<? extends Animal>> possibleAnimals) {
        super('C', "Cave", possibleAnimals, turns -> turns % 5 ==0);
    }
}

package game.mobs;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Player;
import game.weapons.AttackAction;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Behaviour for animals to automatically attack nearby targets
 * @author Leonard Bijak Anak Roland Sagah
 * @version 1.0
 */
public class AttackBehaviour implements Behaviour {
    private final Random random = new Random();
    private final boolean attackOtherAnimals;

    /**
     * Constructs a new AttackBehaviour with specified attack preferences.
     *
     * @param attackOtherAnimals true if this animal can attack other animals, else false
     */
    public AttackBehaviour(boolean attackOtherAnimals) {
        this.attackOtherAnimals = attackOtherAnimals;
    }

    /**
     * Generates an attack action if valid targets are found nearby.
     * Checks all adjacent locations for potential targets and selects one randomly.
     * Returns null if no valid targets are available.
     *
     * @param actor the actor performing the behaviour
     * @param map the game map containing the actor
     * @return an AttackAction if valid targets are found, null otherwise
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {  // Use generateAction, not getAction
        Location currentLocation = map.locationOf(actor);
        List<Actor> targets = new ArrayList<>();
        List<String> directions = new ArrayList<>();

        // Check all adjacent locations for targets
        for (Exit exit : currentLocation.getExits()) {
            Location adjacentLocation = exit.getDestination();
            if (adjacentLocation.containsAnActor()) {
                Actor potentialTarget = adjacentLocation.getActor();
                if (isValidTarget(actor, potentialTarget)) {
                    targets.add(potentialTarget);
                    directions.add(exit.getName());
                }
            }
        }

        if (!targets.isEmpty()) {
            int index = random.nextInt(targets.size());
            Actor target = targets.get(index);
            String direction = directions.get(index);
            return new AttackAction(target, direction, actor.getIntrinsicWeapon());
        }

        return null;
    }

    /**
     * Determines if a target is valid for attack based on the attacker's properties.
     * Implements several rules:
     * - Animals cannot attack themselves
     * - Tamed animals cannot attack their owners
     * - All animals can attack players (unless tamed by them)
     * - Animals can attack other animals only if attackOtherAnimals is true
     *
     * @param attacker the actor considering the attack
     * @param target the potential target actor
     * @return true if the target is valid for attack, false otherwise
     */
    private boolean isValidTarget(Actor attacker, Actor target) {

        if (attacker == target) {
            return false;
        }
        // Tamed animals never attack their owner
        if (attacker instanceof Animal animal && animal.isTamed() && animal.getOwner() == target) {
            return false;
        }
        // Animals can always attack players
        if (target instanceof Player) {
            return true;
        }
        // Check if this animal can attack other animals
        return attackOtherAnimals && target instanceof Animal;
    }
}
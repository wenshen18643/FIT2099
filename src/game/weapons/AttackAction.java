package game.weapons;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.Weapon;

/**
 * Action for attacking other actors
 * @author Leonard Bijak Anak Roland Sagah
 * @version 1.0
 */
public class AttackAction extends Action {
    private final Actor target;
    private final String direction;
    private final Weapon weapon;

    /**
     * Constructor for AttackAction class
     * @param target the Actor to attack
     * @param direction the direction of the target
     * @param weapon the weapon to use for the attack
     */
    public AttackAction(Actor target, String direction, Weapon weapon) {
        this.target = target;
        this.direction = direction;
        this.weapon = weapon;
    }

    /**
     * Execute the attack action and removes the entity if their hitPoints <= 0
     * @param actor The actor performing the action
     * @param map The map the actor is on
     * @return a description of the attack result
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        String result = weapon.attack(actor, target, map);
        if (!target.isConscious()) {
            result += System.lineSeparator() + target.unconscious(actor, map);
        }
        return result;
    }

    /**
     * Menu description of the action
     * @param actor The actor performing the action
     * @return a description for the menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " attacks " + target + " at " + direction + " with " + weapon;
    }
}
package game.inventory;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Player;

/**
 * Action to drink from a bottle
 * @author Leonard Bijak Anak Roland Sagah
 * @version 1.0
 */
public class DrinkAction extends Action {
    private final Bottle bottle;

    /**
     * Constructor
     * @param bottle the bottle to drink from
     */
    public DrinkAction(Bottle bottle) {
        this.bottle = bottle;
    }

    /**
     * Execute the drink action
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return description of the result
     */
    @Override
    public String execute(Actor actor, GameMap map) {
            Player player = (Player) actor;
            if (bottle.drink()) {
                player.increaseHydration(4);
                return actor + " drinks from the bottle. Hydration increased by 4. " +
                        bottle.getUses() + " uses remaining.";
            } else {
                return "The bottle is empty!";
            }
    }

    /**
     * Menu description of the action
     * @param actor The actor performing the action.
     * @return description for the menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " consumes Bottle" ;
    }
}
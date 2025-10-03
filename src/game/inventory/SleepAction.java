package game.inventory;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Player;

/**
 * Action to sleep using a bedroll
 * @author Leonard Bijak Anak Roland Sagah
 * @version 1.0
 */
public class SleepAction extends Action {
    private final Bedroll bedroll;

    /**
     * Constructor
     * @param bedroll the bedroll to sleep on
     */
    public SleepAction(Bedroll bedroll) {
        this.bedroll = bedroll;
    }

    /**
     * Execute the sleep action
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return description of the result
     */
    @Override
    public String execute(Actor actor, GameMap map) {
            Player player = (Player) actor;
            int sleepTurns = bedroll.getSleepTurns();
            player.startSleeping(sleepTurns);
            return actor + " sleeps on the bedroll for " + sleepTurns + " turns";
    }

    /**
     * Menu description of the action
     * @param actor The actor performing the action.
     * @return description for the menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return "Sleep on the bedroll";
    }
}
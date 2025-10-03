package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.mobs.Animal;

/**
 * Action for setting commands on tamed animals.
 * Allows the owner to control the animal's behavior.
 * @author Leonard Bijak Anak Roland Sagah
 * @version 1.0
 */
public class CommandAction extends Action {
    private final Animal animal;
    private final Abilities command;

    /**
     * Constructs a new CommandAction for the specified animal.
     *
     * @param animal the animal to command
     * @param command the command to execute
     */
    public CommandAction(Animal animal, Abilities command) {
        this.animal = animal;
        this.command = command;
    }

    /**
     * Executes the command action, setting the animal's behavior.
     *
     * @param actor the actor performing the action
     * @param map the map containing the actors
     * @return a description of the action result
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        animal.setCommand(command);
        return actor + " sets " + animal + " to " + command;
    }

    /**
     * Returns a description of this action for display in the menu.
     *
     * @param actor the actor performing the action
     * @return a description of the action for the menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return "Set " + animal + " to " + command;
    }
}
package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.displays.Menu;
import edu.monash.fit2099.engine.positions.GameMap;
import game.teleport.Teleporter;

/**
 * An action that opens a sub-menu for the player to choose a teleport destination.
 * @author Jack
 * @version 2.0
 */
public class ChooseDestinationAction extends Action {
    private final Teleporter teleporter;
    private final String teleporterName;

    public ChooseDestinationAction(Teleporter teleporter, String teleporterName) {
        this.teleporter = teleporter;
        this.teleporterName = teleporterName;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        Menu menu = new Menu(teleporter.getTeleportActions());
        return menu.showMenu(actor, new Display()).execute(actor, map);
    }

    @Override
    public String menuDescription(Actor actor) {
        return "Use " + teleporterName;
    }
}
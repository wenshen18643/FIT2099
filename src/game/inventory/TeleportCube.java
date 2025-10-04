package game.inventory;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.ChooseDestinationAction;
import game.teleport.DestinationManager;
import game.teleport.Teleporter;
import game.teleport.effects.CubeMalfunctionEffect;

/**
 * A portable item that can teleport its owner, with a chance to malfunction.
 * @author Jack
 * @version 2.0
 */
public class TeleportCube extends Item implements Teleporter {
    private final DestinationManager destinationManager = new DestinationManager();

    public TeleportCube() {
        super("Teleport cube", '□', true);
    }

    public void addDestination(String description, Location location) {
        this.destinationManager.addDestination(description, location);
    }

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = new ActionList();
        actions.add(new ChooseDestinationAction(this, "Teleport Cube"));
        return actions;
    }

    @Override
    public ActionList getTeleportActions() {
        return destinationManager.getTeleportActions(new CubeMalfunctionEffect());
    }
}
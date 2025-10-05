package game.ground;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.Player;
import game.actions.ChooseDestinationAction;
import game.teleport.DestinationManager;
import game.teleport.Teleporter;
import game.teleport.effects.BurnSourceEffect;

/**
 * A circle on the ground that teleports the player and burns a random
 * tile at the source location.
 * @author JAck
 * @version 2.0
 */
public class TeleportationCircle extends Ground implements Teleporter {
    private final DestinationManager destinationManager = new DestinationManager();

    public TeleportationCircle() {
        super('O', "Teleportation circle");
    }

    public void addDestination(String description, Location location) {
        this.destinationManager.addDestination(description, location);
    }

    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();
        if (actor instanceof Player) {
            actions.add(new ChooseDestinationAction(this, "Teleportation Circle"));
        }
        return actions;
    }

    @Override
    public ActionList getTeleportActions() {
        return destinationManager.getTeleportActions(new BurnSourceEffect());
    }

    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }
}
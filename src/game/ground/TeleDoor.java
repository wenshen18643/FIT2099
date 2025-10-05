package game.ground;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.Player;
import game.actions.ChooseDestinationAction;
import game.teleport.DestinationManager;
import game.teleport.Teleporter;
import game.teleport.effects.BurnDestinationEffect;

/**
 * A door that teleports the player and burns the destination's surroundings.
 * @author Jack
 * @version 2.0
 */
public class TeleDoor extends Ground implements Teleporter {
    private final DestinationManager destinationManager = new DestinationManager();

    public TeleDoor() {
        super('#', "Tele-door");
    }

    public void addDestination(String description, Location location) {
        this.destinationManager.addDestination(description, location);
    }

    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();
        if (actor instanceof Player) {
            actions.add(new ChooseDestinationAction(this, "Tele-door"));
        }
        return actions;
    }

    @Override
    public ActionList getTeleportActions() {
        return destinationManager.getTeleportActions(new BurnDestinationEffect());
    }

    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }
}
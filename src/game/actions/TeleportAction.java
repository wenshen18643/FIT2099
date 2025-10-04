package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.teleport.effects.TeleportEffect;

/**
 * An action to teleport an actor, with a configurable side effect.
 * @author Jack
 * @version 2.0
 */
public class TeleportAction extends Action {
    private final Location destination;
    private final String description;
    private final TeleportEffect effect;

    public TeleportAction(Location destination, String description, TeleportEffect effect) {
        this.destination = destination;
        this.description = description;
        this.effect = effect;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        Location sourceLocation = map.locationOf(actor);
        return effect.apply(actor, sourceLocation, destination, map);
    }

    @Override
    public String menuDescription(Actor actor) {
        return "Teleport to " + description;
    }
}
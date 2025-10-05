package game.mobs;

import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.*;
import game.Abilities;
import game.CommandAction;
import game.Player;
import game.plants.Fruit;
import game.weapons.AttackAction;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Abstract base class for all animals in the game.
 * <p>
 * Animals can be wild or tamed, follow commands from their owner,
 * attack other entities, collect fruits, and interact with the environment.
 * Each animal has a set of behaviours and abilities determining its actions each turn.
 * </p>
 *
 * @author
 * Leonard Bijak Anak Roland Sagah
 * @version 1.0
 */
public abstract class Animal extends Actor {

    /** A mapping of priorities to behaviours controlling the animal's actions. */
    private final Map<Integer, Behaviour> behaviours = new HashMap<>();

    /** A list of abilities that the animal currently possesses. */
    private final List<Abilities> abilities = new ArrayList<>();

    /** The player who owns this animal, if tamed. */
    private Player owner = null;

    /** The current command assigned by the owner (default: FOLLOW). */
    private Abilities command = Abilities.FOLLOW;

    /** The current warmth level of the animal. Determines its survival. */
    private boolean hasWarmth;

    /**
    /**
     * Constructs an animal with the given parameters.
     *
     * @param name the name of the animal
     * @param displayChar the character representing the animal on the map
     * @param hitPoints the animal's initial health
     * @param canAttack whether the animal is capable of attacking
     * @param attackOtherAnimals whether the animal can attack other animals
     * @param warmthLevel the initial warmth level of the animal
     */
    public Animal(String name, char displayChar, int hitPoints, boolean canAttack, boolean attackOtherAnimals, int warmthLevel) {
        super(name, displayChar, hitPoints);
        this.addNewStatistic(Abilities.WARMTH, new BaseActorAttribute(warmthLevel));
        this.hasWarmth = true;
        if (canAttack) {
            behaviours.put(1, new AttackBehaviour(attackOtherAnimals));
        }

        behaviours.put(10, new WanderBehaviour());
        abilities.add(Abilities.TAMEABLE); // all animals are tameable by default
    }

    /**
     * Tames the animal, assigning the specified player as its owner.
     * Removes the TAMEABLE ability once tamed.
     *
     * @param player the player taming the animal
     */
    public void tame(Player player) {
        if (abilities.contains(Abilities.TAMEABLE)) {
            abilities.remove(Abilities.TAMEABLE);
            owner = player;
        }
    }

    public void setHasWarmth(boolean hasWarmth) {
        this.hasWarmth = hasWarmth;
    }

    /**
     * Checks if the animal has already been tamed.
     *
     * @return true if tamed, false otherwise
     */
    public boolean isTamed() {
        return owner != null;
    }

    /**
     * Gets the player who owns this tamed animal.
     *
     * @return the owner player, or null if the animal is wild
     */
    public Player getOwner() {
        return owner;
    }

    /**
     * Checks whether the animal possesses a given ability.
     *
     * @param ability the ability to check
     * @return true if the animal has the ability, false otherwise
     */
    public boolean hasAbility(Abilities ability) {
        return abilities.contains(ability);
    }

    /**
     * Sets the current command given to a tamed animal.
     *
     * @param command the new command (FOLLOW, STAY, ATTACK, or GIVE)
     */
    public void setCommand(Abilities command) {
        this.command = command;
    }

    /**
     * Defines the animal's behaviour each turn.
     * <p>
     * - Wild animals follow their default behaviours (attack, wander). <br>
     * - Tamed animals follow commands from their owner (e.g., FOLLOW, STAY, ATTACK, GIVE). <br>
     * - Animals lose warmth each turn and become unconscious when warmth reaches zero.
     * </p>
     *
     * @param actions the list of allowable actions
     * @param lastAction the last action taken
     * @param map the map containing the actor
     * @param display the display for output
     * @return the action to perform this turn
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, edu.monash.fit2099.engine.displays.Display display) {
        Location myLocation = map.locationOf(this);
        if (hasWarmth) {
            this.modifyAttribute(Abilities.WARMTH, ActorAttributeOperation.DECREASE, 1);
        }

        System.out.println(this.hasWarmth);

        if (this.getAttribute(Abilities.WARMTH) > 0 ) {
            if (isTamed() && owner != null) {
                Location playerLocation = map.locationOf(owner);

                // Auto-collect fruits on the ground
                List<Item> groundItems = new ArrayList<>(myLocation.getItems());
                for (Item item : groundItems) {
                    if (item instanceof Fruit) {
                        this.addItemToInventory(item);
                        myLocation.removeItem(item);
                        display.println(this + " picked up " + item);
                    }
                }

                // Command handling
                switch (command) {
                    case FOLLOW -> {
                        Action move = moveTowards(myLocation, playerLocation);
                        if (!(move instanceof DoNothingAction)) return move;
                    }
                    case ATTACK -> {
                        for (Behaviour behaviour : behaviours.values()) {
                            if (behaviour instanceof AttackBehaviour attackBehaviour) {
                                Action action = attackBehaviour.generateAction(this, map);
                                if (action != null) return action;
                            }
                        }
                    }
                    case STAY -> {
                        return new DoNothingAction();
                    }
                    case GIVE -> {
                        List<Item> toGive = new ArrayList<>();
                        for (Item item : this.getItemInventory()) {
                            if (item instanceof Fruit) {
                                toGive.add(item);
                            }
                        }
                        for (Item item : toGive) {
                            this.removeItemFromInventory(item);
                            owner.addItemToInventory(item);
                            display.println(this + " gives " + item + " to " + owner);
                        }
                    }
                }
                return new DoNothingAction();
            }

            // Wild animal behaviours
            for (Behaviour behaviour : behaviours.values()) {
                Action action = behaviour.generateAction(this, map);
                if (action != null) return action;
            }
        } else {
            unconscious(map);
        }

        return new DoNothingAction();
    }

    /**
     * Generates a movement action towards a target location (typically the owner).
     *
     * @param from the current location
     * @param to the target location
     * @return a MoveAction towards the target, or DoNothingAction if no valid move exists
     */
    private Action moveTowards(Location from, Location to) {
        Location best = null;
        int minDistance = Integer.MAX_VALUE;

        for (Exit exit : from.getExits()) {
            Location dest = exit.getDestination();
            if (dest.canActorEnter(this)) {
                int dist = distance(dest, to);
                if (dist < minDistance) {
                    minDistance = dist;
                    best = dest;
                }
            }
        }

        if (best != null) {
            for (Exit exit : from.getExits()) {
                if (exit.getDestination().equals(best)) {
                    return exit.getDestination().getMoveAction(this, "towards " + owner, exit.getHotKey());
                }
            }
        }

        return new DoNothingAction();
    }

    /**
     * Calculates the Manhattan distance between two locations.
     *
     * @param a the first location
     * @param b the second location
     * @return the Manhattan distance
     */
    private int distance(Location a, Location b) {
        return Math.abs(a.x() - b.x()) + Math.abs(a.y() - b.y());
    }

    /**
     * Returns a list of possible actions that another actor can perform on this animal.
     * <p>
     * - Players can attack wild animals. <br>
     * - Players can tame animals using fruits. <br>
     * - Owners can command their tamed animals (FOLLOW, STAY, ATTACK, GIVE).
     * </p>
     *
     * @param otherActor the actor interacting with this animal
     * @param direction the direction of this animal relative to the other actor
     * @param map the current game map
     * @return an ActionList containing all allowable actions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        if (otherActor instanceof Player player) {
            if (!isTamed()) {
                actions.add(new AttackAction(this, direction, player.getIntrinsicWeapon()));
            }

            if (!isTamed() && hasAbility(Abilities.TAMEABLE)) {
                for (Item item : player.getItemInventory()) {
                    if (item instanceof Fruit) actions.add(new TameAction(this, item));
                }
            }

            if (isTamed() && owner == player) {
                actions.add(new CommandAction(this, Abilities.FOLLOW));
                actions.add(new CommandAction(this, Abilities.STAY));
                actions.add(new CommandAction(this, Abilities.ATTACK));
                actions.add(new CommandAction(this, Abilities.GIVE));
            }
        }

        return actions;
    }

    /**
     * Adds a new behaviour to the animal.
     *
     * @param priority the priority value (lower numbers have higher priority)
     * @param behaviour the behaviour to add
     */
    public void addBehaviour(int priority, Behaviour behaviour) {
        behaviours.put(priority, behaviour);
    }
}

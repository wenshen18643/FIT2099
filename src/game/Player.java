package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Menu;
import game.inventory.Bedroll;
import game.inventory.Bottle;
import game.plants.Consumable;
import game.plants.ConsumeAction;
import game.statuses.Burnable;
import game.statuses.StatusEffect;
import game.statuses.StatusManager;
import game.weapons.BareFist;

/**
 * Class representing the Player.
 * @author Leonard Bijak Anak Roland Sagah, Jack
 * @version 2.0
 */
public class Player extends Actor implements Burnable {
    private int hydrationLevel;
    private int warmthLevel;
    private boolean isSleeping;
    private int sleepTurnsRemaining;
    private final StatusManager statusManager = new StatusManager();

    /**
     * Constructor for the player class
     *
     * @param name Name to call the player in the UI
     * @param displayChar Character to represent the player in the UI
     * @param hitPoints Player's starting number of hit points
     */
    public Player(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.setIntrinsicWeapon(new BareFist());
        this.hydrationLevel = 20;
        this.warmthLevel = 30;
        this.isSleeping = false;
        this.sleepTurnsRemaining = 0;

        // Add starting items
        this.addItemToInventory(new Bedroll());
        this.addItemToInventory(new Bottle());
    }

    /**
     * Skips turns based on the number of turns the player is sleeping.
     * @param turns number of turns the player is asleep
     */
    public void startSleeping(int turns) {
        this.isSleeping = true;
        this.sleepTurnsRemaining = turns;
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        // Handle multi-turn Actions
        if (lastAction.getNextAction() != null)
            return lastAction.getNextAction();

        // Handle sleep state
        if (isSleeping) {
            sleepTurnsRemaining--;
            display.println("ZZZ...(" + sleepTurnsRemaining + " turns remaining)");
            if (sleepTurnsRemaining <= 0) {
                isSleeping = false;
            } else {
                // Return a temporary action that does nothing to skip the turn
                return new DoNothingAction();
            }
        }

        // Process status effects
        String effectMessages = statusManager.processEffects(this);
        if (!effectMessages.isEmpty()) {
            display.println(effectMessages);
        }

        // Decrease hydration and warmth levels when not sleeping
        if (!isSleeping) {
            decreaseHydration(1);
            decreaseWarmth(1);
        }

        if (hydrationLevel <= 0 || warmthLevel <= 0 || !this.isConscious()) {
            unconscious(map);
            return new DoNothingAction();
        }

        // Display player statistics
        display.println(super.toString() + "\nHYDRATION: " + hydrationLevel + "\nWARMTH: " + warmthLevel);

        // Add consumable actions
        for (Item item : getItemInventory()) {
            if (item instanceof Consumable) {
                actions.add(new ConsumeAction((Consumable) item ));
            }
        }

        Menu menu = new Menu(actions);
        return menu.showMenu(this, display);
    }

    @Override
    public void addStatusEffect(StatusEffect effect) {
        this.statusManager.add(effect);
    }

    /**
     * Decreases hydration level by specified amount
     * @param amount the amount to decrease hydration by
     */
    public void decreaseHydration(int amount) {
        hydrationLevel = Math.max(0, hydrationLevel - amount);
    }

    /**
     * Increases hydration level by specified amount
     * @param amount the amount to increase hydration by
     */
    public void increaseHydration(int amount) {
        hydrationLevel += amount;
    }

    /**
     * Increases the player's maximum health points by the specified amount
     * and heals the player by the same amount.
     *
     * @param amount the amount to increase maximum HP by
     */
    public void increaseMaxHP(int amount) {
        this.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.INCREASE, amount);
        this.heal(amount);
    }

    /**
     * Decreases warmth level by specified amount
     * @param amount the amount to decrease warmth by
     */
    public void decreaseWarmth(int amount) {
        warmthLevel = Math.max(0, warmthLevel - amount);
    }

    /**
     * Adds an item to the player's inventory and handles special item initialization.
     * For Bedroll items, resets their dropped state.
     *
     * @param item the item to add to inventory
     */
    @Override
    public void addItemToInventory(Item item) {
        super.addItemToInventory(item);
        if (item instanceof Bedroll) {
            ((Bedroll) item).resetDroppedState();
        }
    }
}
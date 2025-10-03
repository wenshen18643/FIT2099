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
     * Abstract base class for all animals
     * @author Leonard Bijak Anak Roland Sagah
     * @version 1.0
     */
    public abstract class Animal extends Actor {
        private final Map<Integer, Behaviour> behaviours = new HashMap<>();
        private final List<Abilities> abilities = new ArrayList<>();
        private Player owner = null;
        private Abilities command = Abilities.FOLLOW; // default command
        private int warmthLevel;

        /**
         * Constructor for animal class
         * @param name name of the animal
         * @param displayChar character that represents the animal on the map
         * @param hitPoints the animal's health
         * @param canAttack whether the animal can attack or not
         * @param attackOtherAnimals whether the animal can hit other animals
         */
        public Animal(String name, char displayChar, int hitPoints, boolean canAttack, boolean attackOtherAnimals, int warmthLevel) {
            super(name, displayChar, hitPoints);
            this.addNewStatistic(Abilities.WARMTH,new BaseActorAttribute(warmthLevel));
            if (canAttack) {
                behaviours.put(1,new AttackBehaviour(attackOtherAnimals));
            }

            behaviours.put(10,new WanderBehaviour());
            abilities.add(Abilities.TAMEABLE); // all animals can be tamed by default
        }

        /**
         * Tames the animal, making it loyal to the specified player.
         * Removes the TAMEABLE ability once tamed.
         * @param player the player taming the animal
         */
        public void tame(Player player) {
            if (abilities.contains(Abilities.TAMEABLE)) {
                abilities.remove(Abilities.TAMEABLE);
                owner = player;
            }
        }

        /**
         * Checks if the animal is currently tamed.
         *
         * @return true if the animal is tamed, false otherwise
         */
        public boolean isTamed() {
            return owner != null;
        }

        /**
         * Gets the owner of the tamed animal.
         *
         * @return the player who owns this animal, or null if not tamed
         */
        public Player getOwner() {
            return owner;
        }

        /**
         * Checks if the animal has a specific ability.
         *
         * @param ability the ability to check for
         * @return true if the animal has the ability, false otherwise
         */
        public boolean hasAbility(Abilities ability) {
            return abilities.contains(ability);
        }

        /**
         * Sets the current command for the tamed animal.
         *
         * @param command the command to execute (FOLLOW, STAY, ATTACK, GIVE)
         */
        public void setCommand(Abilities command) {
            this.command = command;
        }

        /**
         * Executes the animal's turn, handling both tamed and wild behaviors.
         * Tamed animals follow owner commands, collect fruits, and can transfer items.
         * Wild animals use their natural behaviors (attack and wander).
         *
         * @param actions the list of possible Actions
         * @param lastAction the Action the Actor took last turn
         * @param map the map containing the Actor
         * @param display the display interface for output messages
         * @return the Action to be performed this turn
         */
        @Override
        public Action playTurn(ActionList actions, Action lastAction, GameMap map, edu.monash.fit2099.engine.displays.Display display) {
            Location myLocation = map.locationOf(this);
            this.modifyAttribute(Abilities.WARMTH, ActorAttributeOperation.DECREASE,1);
            System.out.println(this.getAttribute(Abilities.WARMTH));
            if (this.getAttribute(Abilities.WARMTH) > 0) {
                if (isTamed() && owner != null) {
                    Location playerLocation = map.locationOf(owner);

                    // Collect fruits automatically
                    List<Item> groundItems = new ArrayList<>(myLocation.getItems());
                    for (Item item : groundItems) {
                        if (item instanceof Fruit) {
                            this.addItemToInventory(item);   // keep in animal inventory
                            myLocation.removeItem(item);      // remove from map
                            display.println(this + " picked up " + item);
                        }
                    }


                    // Handle commands
                    switch (command) {
                        case FOLLOW -> {
                            Action move = moveTowards(myLocation, playerLocation);
                            if (!(move instanceof DoNothingAction)) return move;
                        }
                        case ATTACK -> {
                            // Use AttackBehaviour to decide a valid target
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
                            // Transfer all fruits in animal inventory to owner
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
                for (Behaviour behaviour : behaviours.values()) {
                    Action action = behaviour.generateAction(this, map);
                    if (action != null) return action;
                }
            }else{
                unconscious(map);
            }

            return new DoNothingAction();
        }

        /**
         * Calculates a movement action towards the player.
         *
         * @param from the current location of the animal
         * @param to the player to move towards
         * @return a MoveAction towards the target, or DoNothingAction if no valid move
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
         * @return the Manhattan distance between the two locations
         */
        private int distance(Location a, Location b) {
            return Math.abs(a.x() - b.x()) + Math.abs(a.y() - b.y());
        }

        /**
         * Returns a list of actions that can be performed on this animal by another actor.
         * Includes attack actions for wild animals and command actions for tamed animals.
         *
         * @param otherActor the actor that might be performing the action
         * @param direction the direction of the otherActor relative to this animal
         * @param map the map containing the actors
         * @return a list of allowable actions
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
                    // Add commands for tamed animal
                    actions.add(new CommandAction(this, Abilities.FOLLOW));
                    actions.add(new CommandAction(this, Abilities.STAY));
                    actions.add(new CommandAction(this, Abilities.ATTACK));
                    actions.add(new CommandAction(this, Abilities.GIVE));
                }
            }

            return actions;
        }

        public void checkWarmth(GameMap map){
            if (this.warmthLevel <= 0 ){
                unconscious(map);
            }
        }

        public void addBehaviour(int priority, Behaviour behaviour) {
            behaviours.put(priority, behaviour);
        }

    }

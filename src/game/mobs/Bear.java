package game.mobs;

import game.weapons.Claws;

/**
 * Represent a bear found in the world
 * @author Leonard Bijak Anak Roland Sagah
 * @version 1.0
 */
public class Bear extends Animal {
    public Bear() {
        super("Bear", 'B', 200, true, true,50,true);
        this.setIntrinsicWeapon(new Claws());
    }

}

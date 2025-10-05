package game.mobs;

import game.weapons.Fangs;

/**
 * Represent a wolf found in the world
 * @author Leonard Bijak Anak Roland Sagah
 * @version 1.0
 */
public class Wolf extends Animal {
    public Wolf() {
        super("Wolf", 'e', 100, true, true,25,true);
        this.setIntrinsicWeapon(new Fangs());
    }
}

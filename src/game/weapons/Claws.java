package game.weapons;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

/**
 * Class representing an intrinsic weapon called claws.
 * This intrinsic weapon deals 75 damage points with an 80% chance
 * to hit the target.
 * @author Leonard Bijak Anak Roland Sagah
 * @version 1.0
 */
public class Claws extends IntrinsicWeapon {
    public Claws() {super(75, "claws", 80, "claws");}
}

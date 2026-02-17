package com.game.engine;

/**
 * {@inheritDoc}
 *
 * <p>
 * Nota: El guerrero aplica un bono de +5 por fuerza física.
 * </p>
 */
public class Warrior extends CombatEngine {

    /**
     * Constructor del guerrero.
     *
     * @param hp puntos de vida iniciales
     * @param mp puntos de magia iniciales
     */
    public Warrior(int hp, int mp) {
        super(hp, mp);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int calculateDamage(int attackPower, int enemyDefense) {
        int baseDamage = super.calculateDamage(attackPower, enemyDefense);
        return baseDamage + 5;
    }
}

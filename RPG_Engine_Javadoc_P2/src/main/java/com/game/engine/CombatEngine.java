package com.game.engine;

/**
 * Motor de combate principal para un RPG.
 *
 * <p>
 * Esta clase define las reglas básicas para calcular el daño entre personajes
 * y gestiona los puntos de vida (HP) y magia (MP).
 * </p>
 *
 * <p><b>Ejemplos de tipos de personajes:</b></p>
 * <table border="1">
 *   <caption>Tipos de Personajes RPG</caption>
 *   <tr>
 *     <th>Clase</th>
 *     <th>Descripción</th>
 *   </tr>
 *   <tr>
 *     <td>Guerrero</td>
 *     <td>Especialista en combate físico con alta defensa.</td>
 *   </tr>
 *   <tr>
 *     <td>Mago</td>
 *     <td>Usa magia poderosa a costa de MP.</td>
 *   </tr>
 * </table>
 *
 * @author Ismael Belhach
 * @version 2.0
 */
public class CombatEngine {

    /**
     * HP (Health Points): puntos de vida del personaje.
     * Si llegan a 0, el personaje queda derrotado.
     */
    private int hp;

    /**
     * MP (Mana Points): energía utilizada para ejecutar magia.
     */
    private int mp;

    /**
     * Constructor del motor de combate.
     *
     * @param hp puntos de vida iniciales
     * @param mp puntos de magia iniciales
     */
    public CombatEngine(int hp, int mp) {
        this.hp = hp;
        this.mp = mp;
    }

    /**
     * Calcula el daño infligido a un enemigo.
     *
     * @param attackPower potencia del ataque del personaje
     * @param enemyDefense defensa del enemigo
     * @return daño final calculado (nunca menor que 0)
     * @throws IllegalStateException si el personaje está derrotado
     *
     * @see #heal(int)
     */
    public int calculateDamage(int attackPower, int enemyDefense) {
        if (this.hp <= 0) {
            throw new IllegalStateException(
                "Un personaje derrotado no puede atacar."
            );
        }
        int damage = attackPower - enemyDefense;
        return Math.max(0, damage);
    }

    /**
     * Cura al personaje aumentando sus puntos de vida.
     *
     * @param amount cantidad de HP restaurados
     * @throws IllegalStateException si el personaje está derrotado
     *
     * @see #calculateDamage(int, int)
     */
    public void heal(int amount) {
        if (this.hp <= 0) {
            throw new IllegalStateException(
                "No se puede curar a un muerto."
            );
        }
        this.hp = Math.min(100, this.hp + amount);
    }

    /**
     * Ejecuta el antiguo sistema de ataque.
     *
     * @deprecated Este método pertenece a un sistema inestable.
     * Usa {@link #calculateDamage(int, int)} en su lugar.
     */
    @Deprecated
    public void oldAttack() {
        System.out.println("Sistema antiguo...");
    }
}

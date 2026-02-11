package com.game.engine;

/**
 * Motor de combate principal para un RPG.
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
 * @version 1.0
 */
public class CombatEngine {

    /**
     * HP (Health Points): Puntos de vida del personaje.
     * Si llegan a 0, el personaje queda derrotado.
     */
    private int hp;

    /**
     * MP (Mana Points): Energía utilizada para ejecutar habilidades mágicas.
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
     * @return el daño final, nunca menor que 0
     * @throws IllegalStateException si el personaje tiene HP igual o menor a 0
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
     * Ejecuta el antiguo sistema de ataque.
     *
     * @deprecated Este método pertenece a un sistema de combate inestable.
     * Usa {@link #calculateDamage(int, int)} en su lugar.
     */
    @Deprecated
    public void oldAttack() {
        System.out.println("Ejecutando ataque del sistema antiguo...");
    }
}

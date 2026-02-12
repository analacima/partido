/*
 *
 * @author ana
 * @since 12/02/2026
 * @version 1.0
 */

package deportes;

public class Jugador {
    public String name;
    public String position;
    public int goals;
    public int energy;
    
    /**
     * Constructor completo con todos los parámetros.
     * 
     * @param nombre Nombre del jugador
     * @param posicion Posición del jugador
     * @param goles Número de goles marcados
     * @param energia Energía de la que dispone el jugador
     */

    public Jugador(String nombre, String posicion, int goles, int energia) {
        this.name = nombre;
        this.position = posicion;
        this.goals = goles;
        this.energy = energia;
    }

    /** Reduce la energía del jugador
     * 
     * @param cantidad 
     */
    public void cansarse(int cantidad) {
        setEnergy(getEnergy() - cantidad);
        if(getEnergy()<=0) {
            System.out.println("¡Agotado! El jugador " + getName() + " no tiene más energía.");
        } else {
            System.out.println(getName() + " tiene " + getEnergy() + " puntos de energía");
        }
    }
    
    /** Enfrenta al jugador con otro, reduce su energía y muestra los goles marcados
     * 
     * @param otroJugador 
     */

    public void enfrentar(Jugador otroJugador) {
        System.out.println(getName() + " se enfrenta a " + otroJugador.getName());
        otroJugador.cansarse(10);
        System.out.println(getName() + " ha marcado " + getGoals() + " goles esta temporada");
    }

    public void mostrarInfo() {
        System.out.println("=============================");
        System.out.println("Jugador: " + getName());
        System.out.println("Posición: " + getPosition());
        System.out.println("Goles: " + getGoals());
        System.out.println("Energía: " + getEnergy());
        System.out.println("=============================");
    }

    /**
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return the position
     */
    public String getPosition() {
        return position;
    }

    /**
     * @param position the position to set
     */
    public void setPosition(String position) {
        this.position = position;
    }

    /**
     * @return the goals
     */
    public int getGoals() {
        return goals;
    }

    /**
     * @param goals the goals to set
     */
    public void setGoals(int goals) {
        this.goals = goals;
    }

    /**
     * @return the energy
     */
    public int getEnergy() {
        return energy;
    }

    /**
     * @param energy the energy to set
     */
    public void setEnergy(int energy) {
        this.energy = energy;
    }
}

package deportes;

public class Partido {

    public static void main(String[] args) {
        Jugador messi = new Jugador("Lionel Messi", "Delantero", 15, 30);
        Jugador benzema = new Jugador("Karim Benzema", "Delantero", 12, 20);

        messi.mostrarInfo();
        benzema.mostrarInfo();

        System.out.println("\n--- Inicio del partido ---\n");

        messi.enfrentar(benzema);
        
        benzema.enfrentar(messi);
        
        messi.enfrentar(benzema);

        System.out.println("\n--- Estado final ---\n");
        messi.mostrarInfo();
        benzema.mostrarInfo();
    }
}

package practicaex1labp2;
import java.util.Random;
public class Jugador {
    private Random rnd = new Random();
    protected String nombre;
    protected int edad;
    protected String nacionalidad;
    protected char pieHabil; // L or R
    protected int rating;
    protected String equipo;

    public Jugador(String nombre, int edad, String nacionalidad,int rating, char pieHabil, String equipo) {
        this.nombre = nombre;
        this.edad = edad;
        this.nacionalidad = nacionalidad;
        this.pieHabil = pieHabil;
        this.rating = rating; // instanceof y sacar promedio de rating
        this.equipo = equipo;
    }

    public int getRating() {return rating;}
    
    
    @Override
    public String toString() {
        return "\n---------------"
                + "\nJugador: " + nombre + ""
                + "\nEdad: " + edad + ""
                + "\nNacionalidad: " + nacionalidad + ""
                + "\nPie Habil: " + pieHabil + ""
                + "\nRating: "+ rating + ""
                + "\nEquipo: " + equipo;
    }
    
}

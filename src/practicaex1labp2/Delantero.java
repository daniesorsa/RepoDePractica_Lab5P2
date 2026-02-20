package practicaex1labp2;
import java.util.Random;
public class Delantero extends Jugador {
    private Random rnd = new Random();
    private int ritmo;
    private int disparo;
    private int regate;

    public Delantero(String nombre, int edad, String nacionalidad, int rating, char pieHabil, String equipo) {
        super(nombre, edad, nacionalidad, rating, pieHabil, equipo);
        this.ritmo = rating();
        this.disparo = rating();
        this.regate = rating();
    }

    public int getRitmo() {return ritmo;}
    public int getDisparo() {return disparo;}
    public int getRegate() {return regate;}

    public void setRitmo(int ritmo) {this.ritmo = ritmo;}
    public void setDisparo(int disparo) {this.disparo = disparo;}
    public void setRegate(int regate) {this.regate = regate;}
    
    //@Override
    public int rating() {
        return rnd.nextInt(1,6) * 13;
    }
}

package practicaex1labp2;
import java.util.Random;
public class Defensa extends Jugador {
    private Random rnd = new Random();
    private int fisico;
    private int ritmo;
    private int entrada;

    public Defensa(String nombre, int edad, String nacionalidad, int rating, char pieHabil, String equipo) {
        super(nombre, edad, nacionalidad, rating, pieHabil, equipo);
        this.fisico = rating();
        this.ritmo = rating();
        this.entrada = rating();
    }
    
    public int getFisico() {return fisico;}
    public int getRitmo() {return ritmo;}
    public int getEntrada() {return entrada;}

    public void setFisico(int fisico) {this.fisico = fisico;}
    public void setRitmo(int ritmo) {this.ritmo = ritmo;}
    public void setEntrada(int entrada) {this.entrada = entrada;}
    
    //@Override
    public int rating() {
        return rnd.nextInt(1,6) * 13;
    }
    
}

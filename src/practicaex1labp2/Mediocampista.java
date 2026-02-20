package practicaex1labp2;
import java.util.Random;
public class Mediocampista extends Jugador {
    private Random rnd = new Random();
    private int vision;
    private int pase;
    private int regate;

    public Mediocampista(String nombre, int edad, String nacionalidad, int rating, char pieHabil, String equipo) {
        super(nombre, edad, nacionalidad, rating, pieHabil, equipo);
        this.vision = rating();
        this.pase = rating();
        this.regate = rating();
    }
    
    public int getVision() {return vision;}
    public int getPase() {return pase;}
    public int getRegate() {return regate;}

    public void setVision(int vision) {this.vision = vision;}
    public void setPase(int pase) {this.pase = pase;}
    public void setRegate(int regate) {this.regate = regate;}
    
    //@Override
    public int rating() {
        return rnd.nextInt(1,6) * 13;
    }
    
}

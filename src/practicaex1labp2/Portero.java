package practicaex1labp2;
import java.util.Random;
public class Portero extends Jugador{
    private Random rnd = new Random();
    private int agarre;
    private int lanzamiento;
    private int pase;

    public Portero(String nombre, int edad, String nacionalidad, int rating, char pieHabil, String equipo) {
        super(nombre, edad, nacionalidad, rating, pieHabil, equipo);
        this.agarre = rating();
        this.lanzamiento = rating();
        this.pase = rating();
    }

    public int getAgarre() {return agarre;}
    public int getLanzamiento() {return lanzamiento;}
    public int getPase() {return pase;}

    public void setAgarre(int agarre) {this.agarre = agarre;}
    public void setLanzamiento(int lanzamiento) {this.lanzamiento = lanzamiento;}
    public void setPase(int pase) {this.pase = pase;}
    
    //@Override
    public int rating() {
        return rnd.nextInt(1,6) * 12;
    }
    
}

package practicaex1labp2;
import java.util.ArrayList;

public class Equipo {
    //Los Equipos cuentan con un Nombre, un País, un Rating y una Plantilla. 
    private String nombre;
    private String pais;
    private double rating;
    private ArrayList<Jugador> plantilla; // Deben ser 4

    public Equipo(String nombre, String pais) {
        this.nombre = nombre;
        this.pais = pais;
        this.rating = ratingEquipo();
        this.plantilla = plantilla;
    }

    public String getNombre() {return nombre;}
    public String getPais() {return pais;}
    public double getRating() {return rating;}
    public ArrayList<Jugador> getPlantilla() {return plantilla;}

    public void setNombre(String nombre) {this.nombre = nombre;}
    public void setPais(String pais) {this.pais = pais;}
    public void setRating(double rating) {this.rating = rating;}
    public void setPlantilla(ArrayList<Jugador> plantilla) {this.plantilla = plantilla;}

    public double ratingEquipo() {
        double rating = 0;
        
        for (Jugador j : plantilla) {
            rating += j.getRating();
        }
        rating /= 4;
        return rating;
    }
    
    @Override
    public String toString() {
        return ""
                + "\nEquipo: " + nombre + ""
                + "\nPais: " + pais + ""
                + "\nRating: " + rating + ""
                + "\nPlantilla: " + plantilla;
    }
    
    

    
    
}

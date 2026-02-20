package practicaex1labp2;
public class Estadio {
    private String nombre;
    private int capacidad;
    private String equipo;

    public Estadio(String nombre, int capacidad, String equipo) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.equipo = equipo;
    }

    public String getNombre() {return nombre;}
    public int getCapacidad() {return capacidad;}
    public String getEquipo() {return equipo;}

    public void setNombre(String nombre) {this.nombre = nombre;}
    public void setCapacidad(int capacidad) {this.capacidad = capacidad;}
    public void setEquipo(String equipo) {this.equipo = equipo;}

    @Override
    public String toString() {
        return "\n-------------------------------"
                + "\nEstadio: " + nombre + ""
                + "\nCapacidad: " + capacidad + ""
                + "\nPertenece al equipo: " + equipo + "\n";
    }
    
    
    
}

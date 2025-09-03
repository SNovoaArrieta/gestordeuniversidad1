package gestion.universidad;

/**
 * Clase abstracta que representa una persona en la universidad.
 */
public abstract class Persona {
    protected final String DNI;
    protected String nombre;
    protected String apellido;
    protected FechaNacimiento fechaNacimiento;

    public Persona(String DNI,String nombre, String apellido, FechaNacimiento fechaNacimiento) {
   
        this.DNI = DNI.trim();
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
    }

    // Getters
    public String getdni(){return DNI; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public FechaNacimiento getFechaNacimiento() { return fechaNacimiento; }

    public abstract String getRol();

    @Override
    public String toString() {
        return "DNI" + DNI +
               "Nombre: " + nombre + " " + apellido + 
               ", Rol: " + getRol() + 
               ", Fecha de Nacimiento: " + fechaNacimiento;
    }
}
package gestion.universidad;

/**
 * Representa a un Administrativo, que es un tipo de Persona.
 */
public class Administrativo extends Persona {

    public Administrativo( String DNI, String nombre, String apellido, FechaNacimiento fechaNacimiento) {
        super( DNI, nombre, apellido, fechaNacimiento);
    }

    @Override
    public String getRol() {
        return "Administrativo";
    }
}
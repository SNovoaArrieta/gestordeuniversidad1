package gestion.universidad;

/**
 * Representa a un Estudiante, que es un tipo de Persona.
 */
public class Estudiante extends Persona {

    public Estudiante(String DNI, String nombre, String apellido, FechaNacimiento fechaNacimiento) {
        super( DNI, nombre, apellido, fechaNacimiento);
    }

    @Override
    public String getRol() {
        return "Estudiante";
    }
}
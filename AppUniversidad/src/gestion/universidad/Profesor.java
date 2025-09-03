package gestion.universidad;
import java.util.HashSet;
import java.util.Set;
/**
 * Representa a un Profesor, que es un tipo de Persona.
 */

public class Profesor extends Persona {

    // ← NUEVO: conjunto de asignaturas sin duplicados
    private Set<String> asignaturas;

    public Profesor(String dni, String nombre, String apellido, FechaNacimiento fechaNacimiento) {
        super(dni, nombre, apellido, fechaNacimiento);
        this.asignaturas = new HashSet<>();
    }

    @Override
    public String getRol() { 
        return "Profesor"; 
    }

    /** Agregar una asignatura (no permite duplicados) */
    public boolean agregarAsignatura(String asignatura) {
        if (asignatura == null || asignatura.isBlank()) {
            System.out.println(">> La asignatura no puede estar vacía.");
            return false;
        }
        if (asignaturas.contains(asignatura)) {
            System.out.println(">> El profesor ya tiene asignada la asignatura: " + asignatura);
            return false;
        }
        asignaturas.add(asignatura);
        System.out.println("Asignatura '" + asignatura + "' agregada al profesor " + nombre + " " + apellido);
        return true;
    }

    /** Listar todas las asignaturas del profesor */
    public Set<String> getAsignaturas() {
        return asignaturas;
    }

    @Override
    public String toString() {
        return super.toString() + 
               ", Asignaturas: " + (asignaturas.isEmpty() ? "Ninguna" : asignaturas);
    }
}

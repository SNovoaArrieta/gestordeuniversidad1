package gestion.universidad;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Clase principal que gestiona los miembros y actividades de la universidad.
 */
public class Universidad {
   private String nombre;
    private Map<String, Persona> participantesPorDni; 
    private List<Actividad> actividades;

    public Universidad(String nombre) {
        this.nombre = nombre;
        this.participantesPorDni = new HashMap<>();
        this.actividades = new ArrayList<>();
    }

    public String getNombre() { 
        return nombre; 
    }

    /** Devuelve todos los participantes */
    public Collection<Persona> getParticipantes() {
        return participantesPorDni.values();
    }

    /** Busca persona por DNI */
    public Persona buscarPorDni(String dni) {
        if (dni == null) return null;
        return participantesPorDni.get(dni.trim());
    }

    /**
     * Agrega un participante si su DNI no existe.
     * @return true si lo agregó; false si ya existía ese DNI.
     */
    public boolean agregarParticipante(Persona persona) {
        String dni = persona.getDni();
        if (participantesPorDni.containsKey(dni)) {
            System.out.println(">> Error: ya existe una persona con DNI " + dni + ".");
            return false;
        }
        participantesPorDni.put(dni, persona);
        System.out.println("Se agregó a " + persona.getNombre() + " " + persona.getApellido() +
                           " (" + persona.getRol() + ") con DNI " + dni + ".");
        return true;
    }

    /** Registra una actividad */
    public void registrarActividad(Actividad actividad) {
        if (actividad == null) return;
        actividades.add(actividad);
        System.out.println("Se registró la actividad: " + actividad);
    }

    public List<Actividad> getActividades() {
        return actividades;
    }

    /** Muestra un resumen general */
    public void mostrarInformacion() {
        System.out.println("\n--- Información de la Universidad: " + nombre + " ---");

        System.out.println("\n=== MIEMBROS DE LA UNIVERSIDAD (" + participantesPorDni.size() + ") ===");
        for (Persona persona : participantesPorDni.values()) {
            System.out.println("- " + persona);
        }

        System.out.println("\n=== ACTIVIDADES REGISTRADAS (" + actividades.size() + ") ===");
        for (Actividad actividad : actividades) {
            System.out.println("- " + actividad);
        }

        System.out.println("\n-------------------------------------------------");
    }
}



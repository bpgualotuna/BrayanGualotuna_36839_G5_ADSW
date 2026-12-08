package CRUD_Estudiante_David.logica;

import CRUD_Estudiante_David.modelo.Estudiante;

public class EstadoReprobado implements EstadoAcademico {
    @Override public String getNombreEstado() { return "No aprobado"; }
    @Override public String mostrarMensaje(Estudiante e) {
        return String.format("%s (%s) -> No aprobado con promedio %.2f (< 14). No pasa.",
                e.getApellidos() + " " + e.getNombres(), e.getId(), e.getPromedio());
    }
}

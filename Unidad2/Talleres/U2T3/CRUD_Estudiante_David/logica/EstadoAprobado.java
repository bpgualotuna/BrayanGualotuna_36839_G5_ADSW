package CRUD_Estudiante_David.logica;

import CRUD_Estudiante_David.modelo.Estudiante;

public class EstadoAprobado implements EstadoAcademico {
    @Override public String getNombreEstado() { return "Aprobado"; }
    @Override public String mostrarMensaje(Estudiante e) {
        return String.format("%s (%s) -> Aprobado con promedio %.2f (>= 14). Pasa de nivel.",
                e.getApellidos() + " " + e.getNombres(), e.getId(), e.getPromedio());
    }
}

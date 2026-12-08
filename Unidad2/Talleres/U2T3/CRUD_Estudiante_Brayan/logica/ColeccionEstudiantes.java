package CRUD_Estudiante_Brayan.logica;

import CRUD_Estudiante_Brayan.modelo.Estudiante;
import java.util.List;

public class ColeccionEstudiantes {
    private final List<Estudiante> estudiantes;

    public ColeccionEstudiantes(List<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }

    public IteradorEstudiantes crearIteradorTodos() {
        return new IteradorListaEstudiantes(estudiantes, false);
    }

    public IteradorEstudiantes crearIteradorAprobados() {
        return new IteradorListaEstudiantes(estudiantes, true);
    }
}

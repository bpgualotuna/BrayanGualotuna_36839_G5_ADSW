package CRUD_Estudiante_Brayan.logica;

import CRUD_Estudiante_Brayan.datos.RepositorioEstudiante;
import CRUD_Estudiante_Brayan.modelo.Estudiante;
import java.util.List;

public class CrudEstudianteBase implements ServicioCrudEstudiante {
    private final RepositorioEstudiante repo;

    public CrudEstudianteBase(RepositorioEstudiante repo) {
        this.repo = repo;
    }

    @Override
    public String agregar(Estudiante e) {
        repo.guardar(e);
        return "Registrado: " + e.getApellidos() + " " + e.getNombres() + " | Promedio: " + e.getPromedio() + " -> " + e.getResultado();
    }

    @Override
    public String actualizar(Estudiante e) {
        repo.actualizar(e);
        return "Actualizado: " + e.getId() + " | Promedio: " + e.getPromedio() + " -> " + e.getResultado();
    }

    @Override
    public String eliminar(String id) {
        repo.eliminar(id);
        return "Eliminado: " + id;
    }

    @Override
    public Estudiante buscarPorId(String id) {
        return repo.buscarPorId(id);
    }

    @Override
    public List<Estudiante> listarTodos() {
        return repo.listarTodos();
    }
}

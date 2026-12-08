package CRUD_Estudiante_Brayan.logica;

import CRUD_Estudiante_Brayan.modelo.Estudiante;
import java.util.List;

public abstract class DecoradorCrudEstudiante implements ServicioCrudEstudiante {
    protected final ServicioCrudEstudiante envuelto;

    public DecoradorCrudEstudiante(ServicioCrudEstudiante envuelto) {
        this.envuelto = envuelto;
    }

    @Override public String agregar(Estudiante e) { return envuelto.agregar(e); }
    @Override public String actualizar(Estudiante e) { return envuelto.actualizar(e); }
    @Override public String eliminar(String id) { return envuelto.eliminar(id); }
    @Override public Estudiante buscarPorId(String id) { return envuelto.buscarPorId(id); }
    @Override public List<Estudiante> listarTodos() { return envuelto.listarTodos(); }
}

package CRUD_Estudiante_Brayan.logica;

import CRUD_Estudiante_Brayan.modelo.Estudiante;
import java.util.List;

public interface ServicioCrudEstudiante {
    String agregar(Estudiante e);
    String actualizar(Estudiante e);
    String eliminar(String id);
    Estudiante buscarPorId(String id);
    List<Estudiante> listarTodos();
}

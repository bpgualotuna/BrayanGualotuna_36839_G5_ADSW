package CRUD_Estudiante_David.logica;

import CRUD_Estudiante_David.datos.RepositorioEstudiante;
import CRUD_Estudiante_David.modelo.Estudiante;
import java.util.List;

public class FachadaGestionAcademica {
    private static final String REGEX_EMAIL = "^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$";
    private final RepositorioEstudiante repo = new RepositorioEstudiante();

    private String validar(String id, String ape, String nom, String email, double p1, double p2, double p3) {
        if (id == null || id.trim().isEmpty()) return "Error: El ID es obligatorio.";
        if (ape == null || ape.trim().isEmpty()) return "Error: Los apellidos son obligatorios.";
        if (nom == null || nom.trim().isEmpty()) return "Error: Los nombres son obligatorios.";
        if (email == null || !email.trim().matches(REGEX_EMAIL)) return "Error: Email invalido.";
        if (p1 < 0 || p1 > 20 || p2 < 0 || p2 > 20 || p3 < 0 || p3 > 20) return "Error: Notas deben estar entre 0 y 20.";
        return null;
    }

    public String registrarEstudiante(String id, String ape, String nom, String email, double p1, double p2, double p3) {
        String err = validar(id, ape, nom, email, p1, p2, p3);
        if (err != null) return err;
        if (repo.buscarPorId(id.trim()) != null) return "Error: El ID ya existe.";
        Estudiante e = new Estudiante(id.trim(), ape.trim(), nom.trim(), email.trim(), p1, p2, p3);
        repo.guardar(e);
        return "Registrado via Facade -> " + e.getEstado().mostrarMensaje(e);
    }

    public String actualizarEstudiante(String id, String ape, String nom, String email, double p1, double p2, double p3) {
        if (repo.buscarPorId(id.trim()) == null) return "Error: No existe el ID " + id;
        String err = validar(id, ape, nom, email, p1, p2, p3);
        if (err != null) return err;
        Estudiante e = new Estudiante(id.trim(), ape.trim(), nom.trim(), email.trim(), p1, p2, p3);
        repo.actualizar(e);
        return "Actualizado via Facade -> " + e.getEstado().mostrarMensaje(e);
    }

    public String eliminarEstudiante(String id) {
        if (repo.buscarPorId(id.trim()) == null) return "Error: No existe el ID " + id;
        repo.eliminar(id.trim());
        return "Eliminado via Facade: " + id;
    }

    public String consultarEstado(String id) {
        Estudiante e = repo.buscarPorId(id.trim());
        if (e == null) return "Error: Estudiante no encontrado.";
        return "[STATE] " + e.getEstado().mostrarMensaje(e);
    }

    public List<Estudiante> listarTodos() {
        return repo.listarTodos();
    }
}

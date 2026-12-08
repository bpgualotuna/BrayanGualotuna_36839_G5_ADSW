package CRUD_Estudiante_Steven.logica;

import CRUD_Estudiante_Steven.datos.RepositorioEstudiante;
import CRUD_Estudiante_Steven.modelo.Estudiante;
import java.util.List;

public class ModuloRegistro {
    private static final String REGEX_EMAIL = "^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$";
    private final RepositorioEstudiante repo;
    private MediadorAcademico mediador;

    public ModuloRegistro(RepositorioEstudiante repo) { this.repo = repo; }
    public void setMediador(MediadorAcademico mediador) { this.mediador = mediador; }

    private String validar(String id, String ape, String nom, String email, double p1, double p2, double p3) {
        if (id == null || id.trim().isEmpty()) return "Error: El ID es obligatorio.";
        if (ape == null || ape.trim().isEmpty()) return "Error: Los apellidos son obligatorios.";
        if (nom == null || nom.trim().isEmpty()) return "Error: Los nombres son obligatorios.";
        if (email == null || !email.trim().matches(REGEX_EMAIL)) return "Error: Email invalido.";
        if (p1 < 0 || p1 > 20 || p2 < 0 || p2 > 20 || p3 < 0 || p3 > 20) return "Error: Notas deben estar entre 0 y 20.";
        return null;
    }

    public String registrar(String id, String ape, String nom, String email, double p1, double p2, double p3) {
        String err = validar(id, ape, nom, email, p1, p2, p3);
        if (err != null) return err;
        if (repo.buscarPorId(id.trim()) != null) return "Error: El ID ya existe.";
        Estudiante e = new Estudiante(id.trim(), ape.trim(), nom.trim(), email.trim(), p1, p2, p3);
        repo.guardar(e);
        String msg = "Registrado: " + e.getApellidos() + " " + e.getNombres() + " | Promedio: " + e.getPromedio() + " -> " + e.getResultado();
        if (mediador != null) mediador.notificar(this, "REGISTRO", msg);
        return msg;
    }

    public String actualizar(String id, String ape, String nom, String email, double p1, double p2, double p3) {
        if (repo.buscarPorId(id.trim()) == null) return "Error: No existe el ID " + id;
        String err = validar(id, ape, nom, email, p1, p2, p3);
        if (err != null) return err;
        Estudiante e = new Estudiante(id.trim(), ape.trim(), nom.trim(), email.trim(), p1, p2, p3);
        repo.actualizar(e);
        String msg = "Actualizado: " + e.getId() + " | Promedio: " + e.getPromedio() + " -> " + e.getResultado();
        if (mediador != null) mediador.notificar(this, "ACTUALIZACION", msg);
        return msg;
    }

    public String eliminar(String id) {
        if (repo.buscarPorId(id.trim()) == null) return "Error: No existe el ID " + id;
        repo.eliminar(id.trim());
        String msg = "Eliminado: " + id;
        if (mediador != null) mediador.notificar(this, "ELIMINACION", msg);
        return msg;
    }

    public List<Estudiante> listarTodos() { return repo.listarTodos(); }
}

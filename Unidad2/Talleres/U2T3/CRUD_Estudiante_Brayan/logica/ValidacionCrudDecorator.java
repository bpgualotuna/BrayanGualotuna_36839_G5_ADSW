package CRUD_Estudiante_Brayan.logica;

import CRUD_Estudiante_Brayan.modelo.Estudiante;

public class ValidacionCrudDecorator extends DecoradorCrudEstudiante {
    private static final String REGEX_EMAIL = "^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$";

    public ValidacionCrudDecorator(ServicioCrudEstudiante envuelto) {
        super(envuelto);
    }

    private String validar(Estudiante e) {
        if (e.getId() == null || e.getId().trim().isEmpty()) return "Error: El ID es obligatorio.";
        if (e.getApellidos() == null || e.getApellidos().trim().isEmpty()) return "Error: Los apellidos son obligatorios.";
        if (e.getNombres() == null || e.getNombres().trim().isEmpty()) return "Error: Los nombres son obligatorios.";
        if (e.getEmail() == null || !e.getEmail().trim().matches(REGEX_EMAIL)) return "Error: Email invalido (usuario@dominio.ext).";
        if (e.getNotaP1() < 0 || e.getNotaP1() > 20 || e.getNotaP2() < 0 || e.getNotaP2() > 20 || e.getNotaP3() < 0 || e.getNotaP3() > 20) {
            return "Error: Las notas P1, P2 y P3 deben estar entre 0 y 20.";
        }
        return null;
    }

    @Override
    public String agregar(Estudiante e) {
        String err = validar(e);
        if (err != null) return err;
        if (envuelto.buscarPorId(e.getId().trim()) != null) return "Error: El ID ya existe (debe ser unico).";
        return super.agregar(e);
    }

    @Override
    public String actualizar(Estudiante e) {
        if (envuelto.buscarPorId(e.getId().trim()) == null) return "Error: No existe el ID " + e.getId();
        String err = validar(e);
        if (err != null) return err;
        return super.actualizar(e);
    }

    @Override
    public String eliminar(String id) {
        if (envuelto.buscarPorId(id.trim()) == null) return "Error: No existe el ID " + id;
        return super.eliminar(id.trim());
    }
}

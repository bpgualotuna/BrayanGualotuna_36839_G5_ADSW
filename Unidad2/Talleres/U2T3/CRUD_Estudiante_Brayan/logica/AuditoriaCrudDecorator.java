package CRUD_Estudiante_Brayan.logica;

import CRUD_Estudiante_Brayan.modelo.Estudiante;

public class AuditoriaCrudDecorator extends DecoradorCrudEstudiante {
    public AuditoriaCrudDecorator(ServicioCrudEstudiante envuelto) {
        super(envuelto);
    }

    @Override
    public String agregar(Estudiante e) {
        String res = super.agregar(e);
        return res.startsWith("Error") ? res : res + " [Decorator Auditoria: CREATE]";
    }

    @Override
    public String actualizar(Estudiante e) {
        String res = super.actualizar(e);
        return res.startsWith("Error") ? res : res + " [Decorator Auditoria: UPDATE]";
    }

    @Override
    public String eliminar(String id) {
        String res = super.eliminar(id);
        return res.startsWith("Error") ? res : res + " [Decorator Auditoria: DELETE]";
    }
}

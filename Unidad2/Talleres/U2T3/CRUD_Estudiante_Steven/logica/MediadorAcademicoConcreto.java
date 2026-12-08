package CRUD_Estudiante_Steven.logica;

public class MediadorAcademicoConcreto implements MediadorAcademico {
    private final ModuloRegistro registro;
    private final ModuloAlertas alertas;

    public MediadorAcademicoConcreto(ModuloRegistro registro, ModuloAlertas alertas) {
        this.registro = registro;
        this.alertas = alertas;
        this.registro.setMediador(this);
    }

    @Override
    public void notificar(Object remitente, String evento, String detalle) {
        if (remitente == registro) {
            alertas.mostrar(evento, detalle);
        }
    }
}

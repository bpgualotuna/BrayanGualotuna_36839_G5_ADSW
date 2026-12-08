package CRUD_Estudiante_Steven.logica;

public class ModuloAlertas {
    private String ultimoAviso = "Sin alertas aun.";

    public void mostrar(String evento, String detalle) {
        this.ultimoAviso = "[MEDIATOR -> ALERTA " + evento + "] " + detalle;
        System.out.println(this.ultimoAviso);
    }

    public String getUltimoAviso() { return ultimoAviso; }
}

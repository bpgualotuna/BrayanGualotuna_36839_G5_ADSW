package CRUD_Estudiante_Steven.logica;

public class NotaParcial implements ComponenteEvaluacion {
    private final String nombre;
    private final double nota;

    public NotaParcial(String nombre, double nota) {
        this.nombre = nombre;
        this.nota = nota;
    }

    @Override public double obtenerPromedio() { return nota; }
    @Override public void mostrarDetalle(String sangria) {
        System.out.printf("%s- %s: %.2f%n", sangria, nombre, nota);
    }
}

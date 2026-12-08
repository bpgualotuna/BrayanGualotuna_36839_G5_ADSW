package CRUD_Estudiante_Steven.logica;

import java.util.ArrayList;
import java.util.List;

public class GrupoEvaluacionComposite implements ComponenteEvaluacion {
    private final String nombre;
    private final List<ComponenteEvaluacion> hijos = new ArrayList<>();

    public GrupoEvaluacionComposite(String nombre) {
        this.nombre = nombre;
    }

    public void agregar(ComponenteEvaluacion c) { hijos.add(c); }

    @Override
    public double obtenerPromedio() {
        if (hijos.isEmpty()) return 0.0;
        double suma = 0.0;
        for (ComponenteEvaluacion c : hijos) suma += c.obtenerPromedio();
        return Math.round((suma / hijos.size()) * 100.0) / 100.0;
    }

    @Override
    public void mostrarDetalle(String sangria) {
        double prom = obtenerPromedio();
        String res = prom >= 14.0 ? "Aprobado" : "No aprobado";
        System.out.printf("%s+ %s [Promedio: %.2f - %s]%n", sangria, nombre, prom, res);
        for (ComponenteEvaluacion c : hijos) c.mostrarDetalle(sangria + "   ");
    }
}

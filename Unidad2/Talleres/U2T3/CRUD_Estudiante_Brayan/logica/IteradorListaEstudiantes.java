package CRUD_Estudiante_Brayan.logica;

import CRUD_Estudiante_Brayan.modelo.Estudiante;
import java.util.ArrayList;
import java.util.List;

public class IteradorListaEstudiantes implements IteradorEstudiantes {
    private final List<Estudiante> lista = new ArrayList<>();
    private int pos = 0;

    public IteradorListaEstudiantes(List<Estudiante> origen, boolean soloAprobados) {
        for (Estudiante e : origen) {
            if (!soloAprobados || e.getPromedio() >= 14.0) {
                lista.add(e);
            }
        }
    }

    @Override public boolean hasNext() { return pos < lista.size(); }
    @Override public Estudiante next() { return lista.get(pos++); }
}

package CRUD_Estudiante_Brayan.logica;

import CRUD_Estudiante_Brayan.modelo.Estudiante;

public interface IteradorEstudiantes {
    boolean hasNext();
    Estudiante next();
}

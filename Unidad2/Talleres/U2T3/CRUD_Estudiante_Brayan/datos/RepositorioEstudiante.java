package CRUD_Estudiante_Brayan.datos;

import CRUD_Estudiante_Brayan.modelo.Estudiante;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class RepositorioEstudiante {
    private static final String ARCHIVO = "CRUD_Estudiante_Brayan/estudiantes.txt";
    private final List<Estudiante> estudiantes = new ArrayList<>();

    public RepositorioEstudiante() {
        cargar();
    }

    public void guardar(Estudiante e) {
        estudiantes.add(e);
        guardarArchivo();
    }

    public Estudiante buscarPorId(String id) {
        return estudiantes.stream().filter(e -> e.getId().equalsIgnoreCase(id)).findFirst().orElse(null);
    }

    public void actualizar(Estudiante e) {
        Estudiante actual = buscarPorId(e.getId());
        if (actual != null) {
            actual.setApellidos(e.getApellidos());
            actual.setNombres(e.getNombres());
            actual.setEmail(e.getEmail());
            actual.setNotaP1(e.getNotaP1());
            actual.setNotaP2(e.getNotaP2());
            actual.setNotaP3(e.getNotaP3());
            guardarArchivo();
        }
    }

    public void eliminar(String id) {
        estudiantes.removeIf(e -> e.getId().equalsIgnoreCase(id));
        guardarArchivo();
    }

    public List<Estudiante> listarTodos() {
        return new ArrayList<>(estudiantes);
    }

    private void cargar() {
        File f = new File(ARCHIVO);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split("\\|");
                if (p.length == 7) {
                    estudiantes.add(new Estudiante(p[0], p[1], p[2], p[3],
                            Double.parseDouble(p[4]), Double.parseDouble(p[5]), Double.parseDouble(p[6])));
                }
            }
        } catch (IOException | NumberFormatException ignored) {
        }
    }

    private void guardarArchivo() {
        File f = new File(ARCHIVO);
        if (f.getParentFile() != null) f.getParentFile().mkdirs();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(f))) {
            for (Estudiante e : estudiantes) {
                bw.write(e.getId() + "|" + e.getApellidos() + "|" + e.getNombres() + "|" + e.getEmail() + "|"
                        + e.getNotaP1() + "|" + e.getNotaP2() + "|" + e.getNotaP3());
                bw.newLine();
            }
        } catch (IOException ignored) {
        }
    }
}

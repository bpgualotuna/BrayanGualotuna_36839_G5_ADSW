package CRUD_Estudiante_Patrones.datos;

import CRUD_Estudiante_Patrones.modelo.Estudiante;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class RepositorioEstudiante {
    private static final String ARCHIVO_DATOS = "CRUD_Estudiante_Patrones/estudiantes.txt";
    private final List<Estudiante> estudiantes = new ArrayList<>();

    public RepositorioEstudiante() {
        cargarDesdeArchivo();
    }

    public boolean existeId(String id) {
        return estudiantes.stream().anyMatch(e -> e.getId().equalsIgnoreCase(id));
    }

    public void guardar(Estudiante estudiante) {
        estudiantes.add(estudiante);
        guardarEnArchivo();
    }

    public Estudiante buscarPorId(String id) {
        return estudiantes.stream().filter(e -> e.getId().equalsIgnoreCase(id)).findFirst().orElse(null);
    }

    public void actualizar(Estudiante estudiante) {
        Estudiante existente = buscarPorId(estudiante.getId());
        if (existente != null) {
            existente.setNombre(estudiante.getNombre());
            existente.setEdad(estudiante.getEdad());
            guardarEnArchivo();
        }
    }

    public void eliminar(String id) {
        estudiantes.removeIf(e -> e.getId().equalsIgnoreCase(id));
        guardarEnArchivo();
    }

    public List<Estudiante> listarTodos() {
        return new ArrayList<>(estudiantes);
    }

    private void cargarDesdeArchivo() {
        File archivo = new File(ARCHIVO_DATOS);
        if (!archivo.exists()) {
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty()) continue;
                String[] partes = linea.split("\\|");
                if (partes.length == 3) {
                    String id = partes[0].trim();
                    String nombre = partes[1].trim();
                    int edad = Integer.parseInt(partes[2].trim());
                    estudiantes.add(new Estudiante(id, nombre, edad));
                }
            }
        } catch (IOException | NumberFormatException ignored) {
        }
    }

    private void guardarEnArchivo() {
        File archivo = new File(ARCHIVO_DATOS);
        if (archivo.getParentFile() != null) {
            archivo.getParentFile().mkdirs();
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            for (Estudiante e : estudiantes) {
                bw.write(e.getId() + "|" + e.getNombre() + "|" + e.getEdad());
                bw.newLine();
            }
        } catch (IOException ignored) {
        }
    }
}

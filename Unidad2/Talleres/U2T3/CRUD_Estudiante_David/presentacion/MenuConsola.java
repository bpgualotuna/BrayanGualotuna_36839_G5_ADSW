package CRUD_Estudiante_David.presentacion;

import CRUD_Estudiante_David.logica.FachadaGestionAcademica;
import CRUD_Estudiante_David.modelo.Estudiante;
import java.util.List;
import java.util.Scanner;

public class MenuConsola {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        FachadaGestionAcademica fachada = new FachadaGestionAcademica();

        while (true) {
            System.out.println("\n=== CRUD ESTUDIANTES - DAVID (FACADE + STATE) ===");
            System.out.println("1. Registrar estudiante y notas  [Facade + State]");
            System.out.println("2. Actualizar estudiante y notas [Facade + State]");
            System.out.println("3. Eliminar estudiante           [Facade]");
            System.out.println("4. Ver todos los estudiantes     [Facade]");
            System.out.println("5. Consultar estado academico    [State]");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            String op = sc.nextLine().trim();

            switch (op) {
                case "1":
                    System.out.print("ID: "); String id = sc.nextLine().trim();
                    System.out.print("Apellidos: "); String ape = sc.nextLine().trim();
                    System.out.print("Nombres: "); String nom = sc.nextLine().trim();
                    System.out.print("Email: "); String em = sc.nextLine().trim();
                    double p1 = leerNota("notaP1 (0-20): ");
                    double p2 = leerNota("notaP2 (0-20): ");
                    double p3 = leerNota("notaP3 (0-20): ");
                    System.out.println("-> " + fachada.registrarEstudiante(id, ape, nom, em, p1, p2, p3));
                    break;
                case "2":
                    System.out.print("ID a actualizar: "); String idA = sc.nextLine().trim();
                    System.out.print("Apellidos: "); String apeA = sc.nextLine().trim();
                    System.out.print("Nombres: "); String nomA = sc.nextLine().trim();
                    System.out.print("Email: "); String emA = sc.nextLine().trim();
                    double a1 = leerNota("notaP1 (0-20): ");
                    double a2 = leerNota("notaP2 (0-20): ");
                    double a3 = leerNota("notaP3 (0-20): ");
                    System.out.println("-> " + fachada.actualizarEstudiante(idA, apeA, nomA, emA, a1, a2, a3));
                    break;
                case "3":
                    System.out.print("ID a eliminar: ");
                    System.out.println("-> " + fachada.eliminarEstudiante(sc.nextLine().trim()));
                    break;
                case "4":
                    List<Estudiante> lista = fachada.listarTodos();
                    System.out.println("--- Estudiantes registrados ---");
                    if (lista.isEmpty()) System.out.println("(Sin datos)");
                    lista.forEach(e -> System.out.println(" * " + e));
                    break;
                case "5":
                    System.out.print("ID a consultar estado: ");
                    System.out.println("-> " + fachada.consultarEstado(sc.nextLine().trim()));
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Opcion no valida.");
            }
        }
    }

    private static double leerNota(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Double.parseDouble(sc.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero decimal valido.");
            }
        }
    }
}

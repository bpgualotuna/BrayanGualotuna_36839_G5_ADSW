package CRUD_Estudiante_Brayan.presentacion;

import CRUD_Estudiante_Brayan.datos.RepositorioEstudiante;
import CRUD_Estudiante_Brayan.logica.*;
import CRUD_Estudiante_Brayan.modelo.Estudiante;
import java.util.Scanner;

public class MenuConsola {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        ServicioCrudEstudiante crud = new AuditoriaCrudDecorator(
                new ValidacionCrudDecorator(
                        new CrudEstudianteBase(new RepositorioEstudiante())));

        while (true) {
            System.out.println("\n=== CRUD ESTUDIANTES - BRAYAN (DECORATOR + ITERATOR) ===");
            System.out.println("1. Registrar estudiante y notas  [Decorator Validacion + Auditoria]");
            System.out.println("2. Actualizar estudiante y notas [Decorator Validacion + Auditoria]");
            System.out.println("3. Eliminar estudiante           [Decorator Validacion + Auditoria]");
            System.out.println("4. Ver todos los estudiantes     [Iterator - Todos]");
            System.out.println("5. Ver solo aprobados (>= 14)    [Iterator - Aprobados]");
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
                    System.out.println("-> " + crud.agregar(new Estudiante(id, ape, nom, em, p1, p2, p3)));
                    break;
                case "2":
                    System.out.print("ID a actualizar: "); String idA = sc.nextLine().trim();
                    System.out.print("Apellidos: "); String apeA = sc.nextLine().trim();
                    System.out.print("Nombres: "); String nomA = sc.nextLine().trim();
                    System.out.print("Email: "); String emA = sc.nextLine().trim();
                    double a1 = leerNota("notaP1 (0-20): ");
                    double a2 = leerNota("notaP2 (0-20): ");
                    double a3 = leerNota("notaP3 (0-20): ");
                    System.out.println("-> " + crud.actualizar(new Estudiante(idA, apeA, nomA, emA, a1, a2, a3)));
                    break;
                case "3":
                    System.out.print("ID a eliminar: ");
                    System.out.println("-> " + crud.eliminar(sc.nextLine().trim()));
                    break;
                case "4":
                    IteradorEstudiantes it1 = new ColeccionEstudiantes(crud.listarTodos()).crearIteradorTodos();
                    System.out.println("--- Lista completa (Iterator) ---");
                    if (!it1.hasNext()) System.out.println("(Sin datos)");
                    while (it1.hasNext()) System.out.println(" * " + it1.next());
                    break;
                case "5":
                    IteradorEstudiantes it2 = new ColeccionEstudiantes(crud.listarTodos()).crearIteradorAprobados();
                    System.out.println("--- Solo aprobados (Iterator) ---");
                    if (!it2.hasNext()) System.out.println("(Ningun aprobado)");
                    while (it2.hasNext()) System.out.println(" * " + it2.next());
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

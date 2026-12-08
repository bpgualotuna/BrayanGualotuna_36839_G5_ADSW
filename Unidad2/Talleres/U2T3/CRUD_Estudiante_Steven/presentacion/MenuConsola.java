package CRUD_Estudiante_Steven.presentacion;

import CRUD_Estudiante_Steven.datos.RepositorioEstudiante;
import CRUD_Estudiante_Steven.logica.*;
import CRUD_Estudiante_Steven.modelo.Estudiante;
import java.util.List;
import java.util.Scanner;

public class MenuConsola {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        ModuloRegistro registro = new ModuloRegistro(new RepositorioEstudiante());
        ModuloAlertas alertas = new ModuloAlertas();
        new MediadorAcademicoConcreto(registro, alertas);

        while (true) {
            System.out.println("\n=== CRUD ESTUDIANTES - STEVEN (COMPOSITE + MEDIATOR) ===");
            System.out.println("1. Registrar estudiante y notas  [Mediator]");
            System.out.println("2. Actualizar estudiante y notas [Mediator]");
            System.out.println("3. Eliminar estudiante           [Mediator]");
            System.out.println("4. Ver todos los estudiantes");
            System.out.println("5. Ver arbol de notas y curso    [Composite]");
            System.out.println("6. Ver ultima alerta             [Mediator]");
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
                    System.out.println("-> " + registro.registrar(id, ape, nom, em, p1, p2, p3));
                    break;
                case "2":
                    System.out.print("ID a actualizar: "); String idA = sc.nextLine().trim();
                    System.out.print("Apellidos: "); String apeA = sc.nextLine().trim();
                    System.out.print("Nombres: "); String nomA = sc.nextLine().trim();
                    System.out.print("Email: "); String emA = sc.nextLine().trim();
                    double a1 = leerNota("notaP1 (0-20): ");
                    double a2 = leerNota("notaP2 (0-20): ");
                    double a3 = leerNota("notaP3 (0-20): ");
                    System.out.println("-> " + registro.actualizar(idA, apeA, nomA, emA, a1, a2, a3));
                    break;
                case "3":
                    System.out.print("ID a eliminar: ");
                    System.out.println("-> " + registro.eliminar(sc.nextLine().trim()));
                    break;
                case "4":
                    List<Estudiante> lista = registro.listarTodos();
                    System.out.println("--- Estudiantes registrados ---");
                    if (lista.isEmpty()) System.out.println("(Sin datos)");
                    lista.forEach(e -> System.out.println(" * " + e));
                    break;
                case "5":
                    GrupoEvaluacionComposite curso = new GrupoEvaluacionComposite("Curso Completo");
                    for (Estudiante e : registro.listarTodos()) {
                        GrupoEvaluacionComposite estComp = new GrupoEvaluacionComposite(e.getApellidos() + " " + e.getNombres() + " [" + e.getId() + "]");
                        estComp.agregar(new NotaParcial("notaP1", e.getNotaP1()));
                        estComp.agregar(new NotaParcial("notaP2", e.getNotaP2()));
                        estComp.agregar(new NotaParcial("notaP3", e.getNotaP3()));
                        curso.agregar(estComp);
                    }
                    System.out.println("--- Arbol de Notas (Composite) ---");
                    curso.mostrarDetalle("");
                    break;
                case "6":
                    System.out.println("-> " + alertas.getUltimoAviso());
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

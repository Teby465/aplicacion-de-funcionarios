package view;

import dao.FuncionarioDao;
import model.Funcionario;
import java.util.List;
import java.util.Scanner;

public class FuncionarioView {

    private static final Scanner sc = new Scanner(System.in);
    private static final FuncionarioDao dao = new FuncionarioDao();

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println("\n--- Sistema de Funcionarios ---");
            System.out.println("1. Agregar funcionario");
            System.out.println("2. Listar funcionarios");
            System.out.println("3. Actualizar funcionario");
            System.out.println("4. Eliminar funcionario");
            System.out.println("0. Salir");
            System.out.print("Ingrese opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    agregar();
                    break;
                case 2:
                    listar();
                    break;
                case 3:
                    actualizar();
                    break;
                case 4:
                    eliminar();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }

        } while (opcion != 0);
    }

    private static void agregar() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Cargo: ");
        String cargo = sc.nextLine();
        System.out.print("Salario: ");
        double salario = sc.nextDouble();
        sc.nextLine();

        Funcionario f = new Funcionario(0, nombre, cargo, salario);
        dao.agregarFuncionario(f);
        System.out.println("Funcionario agregado correctamente.");
    }

    private static void listar() {
        List<Funcionario> lista = dao.obtenerTodosLosFuncionarios();
        if (lista.isEmpty()) {
            System.out.println("No hay funcionarios registrados.");
        } else {
            for (Funcionario f : lista) {
                System.out.println(f);
            }
        }
    }

    private static void actualizar() {
        System.out.print("ID del funcionario a actualizar: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Nuevo nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Nuevo cargo: ");
        String cargo = sc.nextLine();
        System.out.print("Nuevo salario: ");
        double salario = sc.nextDouble();
        sc.nextLine();

        Funcionario f = new Funcionario(id, nombre, cargo, salario);
        dao.actualizarFuncionario(f);
        System.out.println("Funcionario actualizado correctamente.");
    }

    private static void eliminar() {
        System.out.print("ID del funcionario a eliminar: ");
        int id = sc.nextInt();
        sc.nextLine();

        dao.eliminarFuncionario(id);
        System.out.println("Funcionario eliminado correctamente.");
    }
}

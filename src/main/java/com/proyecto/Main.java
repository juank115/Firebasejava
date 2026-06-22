package com.proyecto;

import java.io.IOException;
import java.util.*;
import java.util.concurrent.ExecutionException;

public class Main {

    private static final FirebaseService firebase = new FirebaseService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==============================");
        System.out.println("  App Java + Firebase CRUD");
        System.out.println("==============================");

        try {
            firebase.inicializar();
        } catch (IOException | IllegalStateException e) {
            System.err.println("\nERROR al inicializar Firebase:");
            System.err.println(e.getMessage());
            System.exit(1);
        }

        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            String opcion = scanner.nextLine().trim();

            try {
                switch (opcion) {
                    case "1" -> opcionCargar();
                    case "2" -> opcionBuscar();
                    case "3" -> opcionEditar();
                    case "4" -> opcionEliminar();
                    case "5" -> opcionListar();
                    case "6" -> salir = true;
                    default  -> System.out.println("  Opción no válida.");
                }
            } catch (ExecutionException | InterruptedException e) {
                System.err.println("  Error de Firebase: " + e.getMessage());
            } catch (IOException e) {
                System.err.println("  Error de archivo: " + e.getMessage());
            }
        }

        System.out.println("Hasta luego.");
        scanner.close();
    }

    // ─────────────────────────────────────────
    // Menú
    // ─────────────────────────────────────────
    private static void mostrarMenu() {
        System.out.println();
        System.out.println("--- Menú ---");
        System.out.println("1. Cargar CSV a Firestore");
        System.out.println("2. Buscar por campo");
        System.out.println("3. Editar registro");
        System.out.println("4. Eliminar registro");
        System.out.println("5. Listar todos");
        System.out.println("6. Salir");
        System.out.print("Opción: ");
    }

    // ─────────────────────────────────────────
    // 1 — Cargar CSV
    // ─────────────────────────────────────────
    private static void opcionCargar() throws IOException, ExecutionException, InterruptedException {
        System.out.print("  Ruta del CSV [Enter = src/main/resources/datos.csv]: ");
        String ruta = scanner.nextLine().trim();
        if (ruta.isEmpty()) ruta = "src/main/resources/datos.csv";

        CSVReader lector = new CSVReader();
        List<Registro> registros = lector.leer(ruta);

        if (registros.isEmpty()) {
            System.out.println("  No hay registros válidos para cargar.");
            return;
        }

        System.out.println("  Preview (" + registros.size() + " registros):");
        registros.forEach(r -> System.out.println("  · " + r));

        System.out.print("  ¿Cargar a Firestore? (s/n): ");
        if ("s".equalsIgnoreCase(scanner.nextLine().trim())) {
            firebase.cargarRegistros(registros);
        } else {
            System.out.println("  Carga cancelada.");
        }
    }

    // ─────────────────────────────────────────
    // 2 — Buscar
    // ─────────────────────────────────────────
    private static void opcionBuscar() throws ExecutionException, InterruptedException {
        System.out.println("  Campos disponibles: nombre, apellido, email, telefono, ciudad");
        System.out.print("  Campo: ");
        String campo = sanitizarInput(scanner.nextLine());
        System.out.print("  Valor: ");
        String valor = sanitizarInput(scanner.nextLine());

        List<Registro> resultados = firebase.buscarPorCampo(campo, valor);
        if (resultados.isEmpty()) {
            System.out.println("  Sin resultados.");
        } else {
            System.out.println("  Resultados (" + resultados.size() + "):");
            resultados.forEach(r -> System.out.println("  · " + r));
        }
    }

    // ─────────────────────────────────────────
    // 3 — Editar
    // ─────────────────────────────────────────
    private static void opcionEditar() throws ExecutionException, InterruptedException {
        System.out.print("  ID del registro a editar: ");
        String id = sanitizarInput(scanner.nextLine());

        Map<String, Object> cambios = new HashMap<>();
        System.out.println("  Ingresá los campos a cambiar (Enter para omitir):");

        for (String campo : List.of("nombre", "apellido", "email", "telefono", "ciudad")) {
            System.out.printf("  %s: ", campo);
            String val = sanitizarInput(scanner.nextLine());
            if (!val.isEmpty()) cambios.put(campo, val);
        }

        if (cambios.isEmpty()) {
            System.out.println("  No se indicaron cambios.");
            return;
        }

        firebase.editarRegistro(id, cambios);
    }

    // ─────────────────────────────────────────
    // 4 — Eliminar
    // ─────────────────────────────────────────
    private static void opcionEliminar() throws ExecutionException, InterruptedException {
        System.out.print("  ID del registro a eliminar: ");
        String id = sanitizarInput(scanner.nextLine());

        System.out.print("  ¿Confirmar eliminación de '" + id + "'? (s/n): ");
        if ("s".equalsIgnoreCase(scanner.nextLine().trim())) {
            firebase.eliminarRegistro(id);
        } else {
            System.out.println("  Eliminación cancelada.");
        }
    }

    // ─────────────────────────────────────────
    // 5 — Listar todos
    // ─────────────────────────────────────────
    private static void opcionListar() throws ExecutionException, InterruptedException {
        List<Registro> todos = firebase.listarTodos();
        if (todos.isEmpty()) {
            System.out.println("  La colección está vacía.");
        } else {
            System.out.println("  Total: " + todos.size() + " registro(s):");
            todos.forEach(r -> System.out.println("  · " + r));
        }
    }

    // ─────────────────────────────────────────
    // Validación de input del menú
    // ─────────────────────────────────────────
    private static String sanitizarInput(String input) {
        if (input == null) return "";
        return input.replaceAll("[\\p{Cntrl}]", "").trim();
    }
}

// Archivo: GestionBiblioteca.java
import java.util.List;
import java.util.Scanner;

public class GestionBiblioteca {

    private static Biblioteca biblioteca = new Biblioteca();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // Cargamos datos de ejemplo para no empezar de cero
        cargarDatosIniciales();

        int opcion = 0;
        while (opcion != 9) {
            mostrarMenu();
            try {
                opcion = Integer.parseInt(scanner.nextLine()); // Leemos como texto y convertimos para evitar errores de buffer

                switch (opcion) {
                    case 1:
                        darDeAltaLibro();
                        break;
                    case 2:
                        prestarLibro();
                        break;
                    case 3:
                        devolverLibro();
                        break;
                    case 4:
                        buscarPorAutor();
                        break;
                    case 5:
                        buscarPorAno();
                        break;
                    case 6:
                        imprimirFicha();
                        break;
                    case 7:
                        biblioteca.mostrarInventario();
                        break;
                    case 8:
                        biblioteca.mostrarPrestamosActivos();
                        break;
                    case 9:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un número.");
            }
            System.out.println("\nPresione Enter para continuar...");
            scanner.nextLine(); // Pausa
        }
        scanner.close();
    }

    public static void mostrarMenu() {
        System.out.println("\n===================================");
        System.out.println("   SISTEMA DE GESTIÓN DE BIBLIOTECA   ");
        System.out.println("===================================");
        System.out.println("1. Dar de alta nuevo libro");
        System.out.println("2. Prestar libro");
        System.out.println("3. Devolver libro");
        System.out.println("4. Buscar libro por Autor");
        System.out.println("5. Buscar libro por Año de Publicación");
        System.out.println("6. Imprimir ficha de libro (por ISBN)");
        System.out.println("7. Mostrar inventario completo");
        System.out.println("8. Mostrar préstamos activos");
        System.out.println("9. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void cargarDatosIniciales() {
        // Libros de ejemplo
        biblioteca.agregarLibro(new Libro("978-0321765723", "Cien años de soledad", "Gabriel García Márquez", 1967, 5));
        biblioteca.agregarLibro(new Libro("978-8437604947", "El nombre de la rosa", "Umberto Eco", 1980, 3));
        biblioteca.agregarLibro(new Libro("978-0743273565", "El código Da Vinci", "Dan Brown", 2003, 7));
        biblioteca.agregarLibro(new Libro("978-8497592208", "Don Quijote de la Mancha", "Miguel de Cervantes", 1605, 4));

        // Usuarios de ejemplo
        biblioteca.agregarUsuario(new Usuario("U001", "Ana López"));
        biblioteca.agregarUsuario(new Usuario("U002", "Carlos Pérez"));
        System.out.println("\nDatos iniciales cargados.");
    }

    private static void darDeAltaLibro() {
        try {
            System.out.println("\n--- Alta de Nuevo Libro ---");
            System.out.print("ISBN: ");
            String isbn = scanner.nextLine();
            System.out.print("Título: ");
            String titulo = scanner.nextLine();
            System.out.print("Autor: ");
            String autor = scanner.nextLine();
            System.out.print("Año de Publicación: ");
            int ano = Integer.parseInt(scanner.nextLine());
            System.out.print("Cantidad de copias: ");
            int cantidad = Integer.parseInt(scanner.nextLine());

            Libro nuevoLibro = new Libro(isbn, titulo, autor, ano, cantidad);
            biblioteca.agregarLibro(nuevoLibro);
        } catch (NumberFormatException e) {
            System.out.println("Error en el formato del año o la cantidad. Intente de nuevo.");
        }
    }

    private static void prestarLibro() {
        System.out.println("\n--- Prestar Libro ---");
        System.out.print("ID del Usuario (ej. U001): ");
        String idUsuario = scanner.nextLine();
        System.out.print("ISBN del Libro: ");
        String isbn = scanner.nextLine();

        biblioteca.prestarLibro(isbn, idUsuario);
    }

    private static void devolverLibro() {
        System.out.println("\n--- Devolver Libro ---");
        System.out.print("ID del Usuario que devuelve: ");
        String idUsuario = scanner.nextLine();
        System.out.print("ISBN del Libro a devolver: ");
        String isbn = scanner.nextLine();

        biblioteca.devolverLibro(isbn, idUsuario);
    }

    private static void buscarPorAutor() {
        System.out.println("\n--- Buscar por Autor ---");
        System.out.print("Ingrese el nombre del autor: ");
        String autor = scanner.nextLine();
        List<Libro> resultados = biblioteca.buscarLibroPorAutor(autor);

        if (resultados.isEmpty()) {
            System.out.println("No se encontraron libros de ese autor.");67
        } else {
            System.out.println("Resultados encontrados:");
            resultados.forEach(System.out::println); // Imprime la info de cada libro
        }
    }

    private static void buscarPorAno() {
        System.out.println("\n--- Buscar por Año ---");
        System.out.print("Ingrese el año de publicación: ");
        try {
            int ano = Integer.parseInt(scanner.nextLine());
            List<Libro> resultados = biblioteca.buscarLibroPorAno(ano);

            if (resultados.isEmpty()) {
                System.out.println("No se encontraron libros de ese año.");
            } else {
                System.out.println("Resultados encontrados:");
                resultados.forEach(System.out::println);
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: debe ingresar un número para el año.");
        }
    }

    private static void imprimirFicha() {
        System.out.println("\n--- Imprimir Ficha ---");
        System.out.print("Ingrese el ISBN del libro: ");
        String isbn = scanner.nextLine();
        Libro libro = biblioteca.buscarLibroPorIsbn(isbn);

        if (libro != null) {
            System.out.println(libro.obtenerFicha()); // Llama al método que formatea la ficha
        } else {
            System.out.println("No se encontró ningún libro con ese ISBN.");
        }
    }
}

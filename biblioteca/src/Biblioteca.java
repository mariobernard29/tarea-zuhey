// Archivo: Biblioteca.java
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Biblioteca {

    private List<Libro> catalogo;
    private List<Usuario> usuarios;
    private List<Prestamo> prestamosActivos;

    public Biblioteca() {
        this.catalogo = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.prestamosActivos = new ArrayList<>();
    }

    // --- Gestión de Libros ---

    public void agregarLibro(Libro libro) {
        // Verificamos si el libro (por ISBN) ya existe
        for (Libro existente : catalogo) {
            if (existente.getIsbn().equals(libro.getIsbn())) {
                // Si ya existe, solo aumentamos la cantidad
                existente.setCantidadTotal(existente.getCantidadTotal() + libro.getCantidadTotal());
                existente.setCantidadDisponible(existente.getCantidadDisponible() + libro.getCantidadTotal());
                System.out.println("Se actualizó la cantidad del libro existente: " + libro.getTitulo());
                return;
            }
        }
        // Si es nuevo, lo agregamos
        catalogo.add(libro);
        System.out.println("Libro agregado al catálogo: " + libro.getTitulo());
    }

    public boolean darDeBajaLibro(String isbn) {
        Libro libroARemover = buscarLibroPorIsbn(isbn);
        if (libroARemover != null) {
            catalogo.remove(libroARemover);
            return true;
        }
        return false;
    }

    public Libro buscarLibroPorIsbn(String isbn) {
        for (Libro libro : catalogo) {
            if (libro.getIsbn().equals(isbn)) {
                return libro;
            }
        }
        return null; // No encontrado
    }

    public List<Libro> buscarLibroPorAutor(String autor) {
        // Usamos Streams de Java para una búsqueda más moderna
        return catalogo.stream()
                .filter(libro -> libro.getAutor().equalsIgnoreCase(autor))
                .collect(Collectors.toList());
    }

    public List<Libro> buscarLibroPorAno(int ano) {
        return catalogo.stream()
                .filter(libro -> libro.getAnoPublicacion() == ano)
                .collect(Collectors.toList());
    }

    public void mostrarInventario() {
        System.out.println("\n--- INVENTARIO TOTAL DE LA BIBLIOTECA ---");
        if (catalogo.isEmpty()) {
            System.out.println("El catálogo está vacío.");
            return;
        }
        for (Libro libro : catalogo) {
            System.out.println(libro.getTitulo() + " - " +
                    "Autor: " + libro.getAutor() + " - " +
                    "Disponibles: " + libro.getCantidadDisponible() + "/" + libro.getCantidadTotal());
        }
        System.out.println("----------------------------------------");
    }

    // --- Gestión de Usuarios ---

    public void agregarUsuario(Usuario usuario) {
        usuarios.add(usuario);
        System.out.println("Usuario registrado: " + usuario.getNombre());
    }

    public Usuario buscarUsuarioPorId(String idUsuario) {
        for (Usuario u : usuarios) {
            if (u.getIdUsuario().equals(idUsuario)) {
                return u;
            }
        }
        return null;
    }


    // --- Gestión de Préstamos ---

    public boolean prestarLibro(String isbn, String idUsuario) {
        Libro libro = buscarLibroPorIsbn(isbn);
        Usuario usuario = buscarUsuarioPorId(idUsuario);

        if (libro == null) {
            System.out.println("Error: El libro no existe.");
            return false;
        }
        if (usuario == null) {
            System.out.println("Error: El usuario no está registrado.");
            return false;
        }

        if (libro.getCantidadDisponible() > 0) {
            // Reducimos la cantidad disponible
            libro.setCantidadDisponible(libro.getCantidadDisponible() - 1);

            // Creamos y registramos el préstamo
            Prestamo nuevoPrestamo = new Prestamo(isbn, idUsuario);
            prestamosActivos.add(nuevoPrestamo);

            System.out.println("Préstamo exitoso: '" + libro.getTitulo() + "' prestado a " + usuario.getNombre());
            System.out.println("Fecha de devolución: " + nuevoPrestamo.getFechaDevolucion());
            return true;
        } else {
            System.out.println("Error: No hay copias disponibles de '" + libro.getTitulo() + "'.");
            return false;
        }
    }

    public boolean devolverLibro(String isbn, String idUsuario) {
        Prestamo prestamoADevolver = null;
        for (Prestamo p : prestamosActivos) {
            if (p.getIsbnLibro().equals(isbn) && p.getIdUsuario().equals(idUsuario)) {
                prestamoADevolver = p;
                break;
            }
        }

        if (prestamoADevolver != null) {
            // Eliminamos el préstamo de la lista de activos
            prestamosActivos.remove(prestamoADevolver);

            // Aumentamos la cantidad disponible del libro
            Libro libro = buscarLibroPorIsbn(isbn);
            if (libro != null) {
                libro.setCantidadDisponible(libro.getCantidadDisponible() + 1);
            }

            System.out.println("Devolución exitosa del libro: " + libro.getTitulo());
            return true;
        } else {
            System.out.println("Error: No se encontró un préstamo activo para ese libro y usuario.");
            return false;
        }
    }

    public void mostrarPrestamosActivos() {
        System.out.println("\n--- PRÉSTAMOS ACTIVOS ---");
        if (prestamosActivos.isEmpty()) {
            System.out.println("No hay libros prestados actualmente.");
            return;
        }
        for (Prestamo p : prestamosActivos) {
            Libro l = buscarLibroPorIsbn(p.getIsbnLibro());
            Usuario u = buscarUsuarioPorId(p.getIdUsuario());
            System.out.println("Libro: " + l.getTitulo() + " | Usuario: " + u.getNombre() + " | Vence: " + p.getFechaDevolucion());
        }
        System.out.println("---------------------------");
    }
}
// Archivo: Libro.java
import java.util.Objects;

public class Libro {
    private String isbn; // Usaremos el ISBN como ID único
    private String titulo;
    private String autor;
    private int anoPublicacion;
    private int cantidadTotal;
    private int cantidadDisponible;

    public Libro(String isbn, String titulo, String autor, int anoPublicacion, int cantidad) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacion = anoPublicacion;
        this.cantidadTotal = cantidad;
        this.cantidadDisponible = cantidad; // Al inicio, todos están disponibles
    }

    // --- Getters (para leer datos) ---
    public String getIsbn() { return isbn; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAnoPublicacion() { return anoPublicacion; }
    public int getCantidadTotal() { return cantidadTotal; }
    public int getCantidadDisponible() { return cantidadDisponible; }

    // --- Setters (para modificar datos) ---
    public void setCantidadTotal(int cantidadTotal) {
        this.cantidadTotal = cantidadTotal;
    }

    public void setCantidadDisponible(int cantidadDisponible) {
        this.cantidadDisponible = cantidadDisponible;
    }

    // Método para "imprimir la ficha"
    public String obtenerFicha() {
        return "---------------------------------\n" +
                "FICHA DE LIBRO\n" +
                "---------------------------------\n" +
                "Título: " + titulo + "\n" +
                "Autor: " + autor + "\n" +
                "Año: " + anoPublicacion + "\n" +
                "ISBN: " + isbn + "\n" +
                "Inventario: " + cantidadDisponible + " disponibles de " + cantidadTotal + "\n" +
                "---------------------------------";
    }

    @Override
    public String toString() {
        return "Libro [Título=" + titulo + ", Autor=" + autor + ", Año=" + anoPublicacion + ", ISBN=" + isbn + ", Disp=" + cantidadDisponible + "]";
    }

    // Métodos 'equals' y 'hashCode' para que las búsquedas en listas funcionen bien
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Libro libro = (Libro) o;
        return isbn.equals(libro.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }
}
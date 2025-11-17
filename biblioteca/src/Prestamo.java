// Archivo: Prestamo.java
import java.time.LocalDate;

public class Prestamo {
    private String isbnLibro;
    private String idUsuario;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion; // Fecha límite para devolver

    public Prestamo(String isbnLibro, String idUsuario) {
        this.isbnLibro = isbnLibro;
        this.idUsuario = idUsuario;
        this.fechaPrestamo = LocalDate.now();
        this.fechaDevolucion = this.fechaPrestamo.plusWeeks(2); // Damos 2 semanas de préstamo
    }

    public String getIsbnLibro() { return isbnLibro; }
    public String getIdUsuario() { return idUsuario; }
    public LocalDate getFechaDevolucion() { return fechaDevolucion; }

    @Override
    public String toString() {
        return "Prestamo [Libro (ISBN)=" + isbnLibro + ", Usuario (ID)=" + idUsuario + ", Fecha Límite=" + fechaDevolucion + "]";
    }
}
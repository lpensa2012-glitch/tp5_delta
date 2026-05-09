package unlar.edu.ar.Service;

import java.time.LocalDate;
import java.util.*;

import unlar.edu.ar.Model.*;

public class Biblioteca {

    private Map<String, Libro> libros = new HashMap<>();
    private Map<String, Estudiante> estudiantes = new HashMap<>();
    private Set<Prestamo> prestamos = new HashSet<>();

    // LIBROS
    public void agregarLibro(Libro libro) {
        libros.put(libro.getIsbn(), libro);
    }

    public void listarLibros() {
        libros.values().forEach(System.out::println);
    }

    // ESTUDIANTES
    public void agregarEstudiante(Estudiante e) {
        estudiantes.put(e.getLegajo(), e);
    }

    public void listarEstudiantes() {
        estudiantes.values().forEach(e ->
            System.out.println(e.getLegajo() + " -> " + e.getNombre()));
    }

    // PRÉSTAMO
    public void registrarPrestamo(String isbn, String legajo) throws Exception {

        Libro libro = libros.get(isbn);
        if (libro == null) throw new Exception("Libro no encontrado");

        Estudiante est = estudiantes.get(legajo);
        if (est == null) throw new Exception("Estudiante no encontrado");

        if (!libro.isDisponible()) throw new Exception("Libro no disponible");

        Prestamo p = new Prestamo(libro, est, LocalDate.now(), LocalDate.now().plusDays(7));
        prestamos.add(p);

        libro.setDisponible(false);
    }

    public void listarPrestamos() {
        prestamos.forEach(System.out::println);
    }

    public void registrarDevolucion(String isbn) {
        for (Prestamo p : prestamos) {
            if (p.getLibro().getIsbn().equals(isbn)) {
                p.getLibro().setDisponible(true);
                System.out.println("Libro devuelto: " + p.getLibro().getTitulo());
                return;
            }
        }
    }

    // BÚSQUEDA
    public List<Libro> buscarPorTitulo(String texto) {
        List<Libro> resultado = new ArrayList<>();
        for (Libro l : libros.values()) {
            if (l.getTitulo().toLowerCase().contains(texto.toLowerCase())) {
                resultado.add(l);
            }
        }
        return resultado;
    }

    // LISTADO POR ESTUDIANTE
    public void listarPrestamosPorEstudiante(String legajo) {
        for (Prestamo p : prestamos) {
            if (p.getEstudiante().getLegajo().equals(legajo)) {
                System.out.println(p);
            }
        }
    }

    // MULTA
    public double calcularMulta(int dias, double montoPorDia) {
        return dias * montoPorDia;
    }
}
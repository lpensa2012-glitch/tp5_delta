package unlar.edu.ar.Ui;

import unlar.edu.ar.Model.Estudiante;
import unlar.edu.ar.Model.Libro;
import unlar.edu.ar.Service.Biblioteca;

public class App {

    public static void main(String[] args) {

        Biblioteca biblio = new Biblioteca();

        // LIBROS
        biblio.agregarLibro(new Libro("123", "Titulo 1", "Autor 1", 2023, true));
        biblio.agregarLibro(new Libro("124", "Titulo 2", "Autor 2", 2022, true));
        biblio.agregarLibro(new Libro("125", "Titulo 3", "Autor 3", 2020, true));
      
        biblio.agregarLibro(new Libro("126", "Titulo 4", "Autor 4", 2021, true));
        biblio.agregarLibro(new Libro("127", "Titulo 5", "Autor 5", 2019, true));

        System.out.println("=== LIBROS ===");
        biblio.listarLibros();

        // ESTUDIANTES
        biblio.agregarEstudiante(new Estudiante("E1", "Luciano", "Sistemas", "mail1"));
        biblio.agregarEstudiante(new Estudiante("E2", "Florencia", "Medicina", "mail2"));
        biblio.agregarEstudiante(new Estudiante("E3", "Gaston", "Odontologia", "mail3"));
        biblio.agregarEstudiante(new Estudiante("E4", "Lucas", "Arquitectura", "mail4"));

        System.out.println("\n=== ESTUDIANTES ===");
        biblio.listarEstudiantes();

        // PRÉSTAMOS
        try {
            biblio.registrarPrestamo("123", "E1");
            biblio.registrarPrestamo("124", "E2");
            biblio.registrarPrestamo("125", "E3");
            biblio.registrarPrestamo("126", "E4");

            // ERROR (no existe estudiante)
            biblio.registrarPrestamo("127", "E5");

            // ERROR (libro ya prestado)
            biblio.registrarPrestamo("126", "E4");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== PRÉSTAMOS ===");
        biblio.listarPrestamos();

        // DEVOLUCIÓN
        biblio.registrarDevolucion("123");

        // BÚSQUEDA
        System.out.println("\nBusqueda:");
        biblio.buscarPorTitulo("titulo").forEach(System.out::println);

        // LISTADO
        System.out.println("\nPrestamos del estudiante:");
        biblio.listarPrestamosPorEstudiante("E1");

        // MULTA
        double multa = biblio.calcularMulta(15, 10);
        System.out.println("\nMulta por 15 dias: $" + multa);
    }
}
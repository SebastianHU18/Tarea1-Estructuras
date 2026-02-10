package Tarea1;

import excepcionesTarea1.*;

public class Main {

    public static void main(String[] args) { // el main se hace en parte con ayuda de la IA

        try {
            System.out.println("=== CREACIÓN DE BIBLIOTECA ===");
            Biblioteca biblioteca = new Biblioteca(2, 2, 2);

            System.out.println("\n=== REGISTRO DE LIBROS ===");
            biblioteca.agregarLibro(new Libro("ISBN10", "1984", "George Orwell", 1));
            biblioteca.agregarLibro(new Libro("ISBN20", "Fahrenheit 451", "Ray Bradbury", 1));

            try {
                biblioteca.agregarLibro(new Libro("ISBN30", "Libro extra", "Autor X", 1));
            } catch (CapacidadLlenaExcepcion e) {
                System.out.println("Error: capacidad de libros llena");
            }

            System.out.println("\n=== REGISTRO DE USUARIOS ===");
            biblioteca.registrarUsuario(new Estudiante("E10", "Ana", "ana@mail.com", 4));
            biblioteca.registrarUsuario(new Profesor("P10", "Carlos", "carlos@mail.com", "Matemáticas"));

            try {
                biblioteca.registrarUsuario(new Estudiante("E20", "Luis", "luis@mail.com", 3));
            } catch (CapacidadLlenaExcepcion e) {
                System.out.println("Error: capacidad de usuarios llena");
            }

            System.out.println("\n=== PRÉSTAMOS VÁLIDOS ===");
            String p1 = biblioteca.prestar("E10", "ISBN10", 5);
            System.out.println("Préstamo creado: " + p1);

            System.out.println("\n=== PRÉSTAMOS INVÁLIDOS ===");

            try {
                biblioteca.prestar("E10", "ISBN20", -3);
            } catch (DiasPrestamoInvlidosExcepcion e) {
                System.out.println("Error: días de préstamo inválidos");
            }

            try {
                biblioteca.prestar("E10", "ISBN10", 3);
            } catch (CopiaNoDisponibleExcepcion e) {
                System.out.println("Error: no hay copias disponibles");
            }

            try {
                biblioteca.prestar("X99", "ISBN20", 3);
            } catch (UsuarioNoExisteExcepcion e) {
                System.out.println("Error: usuario no existe");
            }

            try {
                biblioteca.prestar("P10", "ISBN99", 3);
            } catch (LibroNoExisteExcepcion e) {
                System.out.println("Error: libro no existe");
            }

            System.out.println("\n=== LIBROS DISPONIBLES ===");
            System.out.println(biblioteca.listarLibrosDisponibles());

            System.out.println("\n=== PRÉSTAMOS ACTIVOS ===");
            System.out.println(biblioteca.listarPrestamosActivos());

            System.out.println("\n=== DEVOLUCIÓN ===");
            biblioteca.devolver(p1);
            System.out.println("Libro devuelto correctamente");

            try {
                biblioteca.devolver(p1);
            } catch (PrestamosYaDevueltoExcepcion e) {
                System.out.println("Error: préstamo ya devuelto");
            }

            try {
                biblioteca.devolver("PX");
            } catch (PrestamoNoExisteExcepcion e) {
                System.out.println("Error: préstamo no existe");
            }

            System.out.println("\n=== ESTADO FINAL ===");
            System.out.println("Libros disponibles:");
            System.out.println(biblioteca.listarLibrosDisponibles());

            System.out.println("Préstamos activos:");
            System.out.println(biblioteca.listarPrestamosActivos());

        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }
}

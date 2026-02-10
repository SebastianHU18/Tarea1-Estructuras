package Tarea1;

import excepcionesTarea1.CapacidadLlenaExcepcion;
import excepcionesTarea1.CopiaNoDisponibleExcepcion;

public class Libro {
    private String isbn;
    private String titulo;
    private String autor;
    private int totalCopias;
    private int copiasDisponibles;

    public Libro(String isbn, String titulo, String autor, int totalCopias) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        if (totalCopias <= 0) {
            throw new IllegalArgumentException("El total de copias debe ser mayor que cero");
        }

        this.totalCopias = totalCopias;
    }

    public int getCopiasDisponibles() {
        return copiasDisponibles;
    }

    public String getIsbn() {
        return isbn;
    }

    public void disminuirCopia() throws CopiaNoDisponibleExcepcion {
        if (copiasDisponibles == 0) {
            throw new CopiaNoDisponibleExcepcion();
        }
        copiasDisponibles--;
    }

    public void aumentarCopia() throws CapacidadLlenaExcepcion {
        if (copiasDisponibles < totalCopias) {
            copiasDisponibles++;
        }else {
            throw new CapacidadLlenaExcepcion();
        }
    }

    @Override
    public String toString() {
        return "Libro{" +
                "isbn='" + isbn + '\'' +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", totalCopias=" + totalCopias +
                ", copiasDisponibles=" + copiasDisponibles +
                '}';
    }
}

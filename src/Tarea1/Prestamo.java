package Tarea1;

public class Prestamo {
    private String idPrestamo;
    private Usuario usuario;
    private Libro libro;
    private int diasPrestamo;
    private EstadoPrestamo estadoPrestamo;

    public Prestamo(String idPrestamo, Usuario usuario, Libro libro, int diasPrestamo) {
        this.idPrestamo = idPrestamo;
        this.usuario = usuario;
        this.libro = libro;
        this.diasPrestamo = diasPrestamo;
        this.estadoPrestamo = EstadoPrestamo.ACTIVO;
    }

    public String getIdPrestamo() {
        return idPrestamo;
    }

    public EstadoPrestamo getEstadoPrestamo() {
        return estadoPrestamo;
    }

    public void marcarDevuelto(){
        this.estadoPrestamo = EstadoPrestamo.DEVUELTO;
    } ///////////////////////////////////////////////

    public Libro getLibro() {
        return libro;
    }

    @Override
    public String toString() {
        return "Prestamo{" +
                "idPrestamo='" + idPrestamo + '\'' +
                ", usuario=" + usuario +
                ", libro=" + libro +
                ", diasPrestamo=" + diasPrestamo +
                ", estadoPrestamo=" + estadoPrestamo +
                '}';
    }

}

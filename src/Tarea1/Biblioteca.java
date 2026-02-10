package Tarea1;

import excepcionesTarea1.*;

public class Biblioteca {
    private Libro[] catalogo;
    private int numLibros;

    private Usuario[] usuarios;
    private int numUsuarios;

    private Prestamo[] prestamos;
    private int numPrestamos;

    public Biblioteca(int capLibros, int capUsuarios, int capPrestamos) {

        catalogo = new Libro[capLibros];
        usuarios = new Usuario[capUsuarios];
        prestamos = new Prestamo[capPrestamos];

        numLibros = 0;
        numUsuarios = 0;
        numPrestamos = 0;
    }
    public void agregarLibro(Libro l) throws CapacidadLlenaExcepcion {

        if (numLibros == catalogo.length) {
            throw new CapacidadLlenaExcepcion();
        }

        catalogo[numLibros] = l;
        numLibros++;
    }

    public void registrarUsuario(Usuario u) throws CapacidadLlenaExcepcion {

        if (numUsuarios == usuarios.length) {
            throw new CapacidadLlenaExcepcion();
        }

        usuarios[numUsuarios] = u;
        numUsuarios++;
    }
    public String prestar(String userId, String isbn, int dias)
            throws UsuarioNoExisteExcepcion,
            LibroNoExisteExcepcion,
            DiasPrestamoInvlidosExcepcion,
            CopiaNoDisponibleExcepcion,
            CapacidadLlenaExcepcion {

        if (dias <= 0) {
            throw new DiasPrestamoInvlidosExcepcion();
        }

        int posUsuario = buscarUsuarioPorId(userId);
        int posLibro = buscarLibroPorIsbn(isbn);

        Usuario usuario = usuarios[posUsuario];
        Libro libro = catalogo[posLibro];

        if (usuario instanceof Estudiante && dias > 7) {
            throw new DiasPrestamoInvlidosExcepcion();
        }

        if (usuario instanceof Profesor && dias > 14) {
            throw new DiasPrestamoInvlidosExcepcion();
        }

        if (numPrestamos == prestamos.length) {
            throw new CapacidadLlenaExcepcion();
        }

        String idPrestamo = "Prestamo- " + (numPrestamos + 1);
        Prestamo p = new Prestamo(idPrestamo, usuario, libro, dias);

        prestamos[numPrestamos] = p;
        numPrestamos++;

        libro.disminuirCopia();

        return idPrestamo;
    }


    public void devolver(String idPrestamo)
            throws PrestamoNoExisteExcepcion,
            PrestamosYaDevueltoExcepcion,
            CapacidadLlenaExcepcion {

        int pos = buscarPrestamoPorId(idPrestamo);
        Prestamo p = prestamos[pos];

        if (p.getEstadoPrestamo() == EstadoPrestamo.DEVUELTO) {
            throw new PrestamosYaDevueltoExcepcion();
        }

        p.marcarDevuelto();
        p.getLibro().aumentarCopia();
    }

    public String listarLibrosDisponibles() {

        String resultado = "";

        for (int i = 0; i < numLibros; i++) {
            if (catalogo[i].getCopiasDisponibles() > 0) {
                resultado += catalogo[i] + "\n";
            }
        }

        return resultado;
    }

    public String listarPrestamosActivos() {
        String resultado = "";

        for (int i = 0; i < numPrestamos; i++) {
            if (prestamos[i].getEstadoPrestamo() == EstadoPrestamo.ACTIVO) {
                resultado += prestamos[i] + "\n";
            }
        }
        return resultado;
    }


    private int buscarLibroPorIsbn(String isbn) throws LibroNoExisteExcepcion {

        for (int i = 0; i < numLibros; i++) {
            if (catalogo[i].getIsbn().equals(isbn)) {
                return i;
            }
        }

        throw new LibroNoExisteExcepcion();
    }

    private int buscarUsuarioPorId(String userId) throws UsuarioNoExisteExcepcion {

        for (int i = 0; i < numUsuarios; i++) {
            if (usuarios[i].getId().equals(userId)) {
                return i;
            }
        }

        throw new UsuarioNoExisteExcepcion();
    }

    private int buscarPrestamoPorId(String idPrestamo)
            throws PrestamoNoExisteExcepcion {

        for (int i = 0; i < numPrestamos; i++) {
            if (prestamos[i].getIdPrestamo().equals(idPrestamo)) {
                return i;
            }
        }

        throw new PrestamoNoExisteExcepcion();
    }
}


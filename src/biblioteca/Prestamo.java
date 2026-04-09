
package biblioteca;


public class Prestamo {
    
    private Usuario usuario;
    private Libro libro;
    private String fecha;

    public Usuario getUsuario() {
        return usuario;
    }

    public Libro getLibro() {
        return libro;
    }

    public String getFecha() {
        return fecha;
    }

    public Prestamo(Usuario usuario, Libro libro) {
        this.usuario = usuario;
        this.libro = libro;
        this.fecha = fecha;
    }
    
    
}

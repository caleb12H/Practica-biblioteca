
package biblioteca;

public class Libro implements Prestable {
    
    private String titulo;
    private String autor;
    private String isbn;
    private EstadoLibro estado;

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public EstadoLibro getEstado() {
        return estado;
    }

    public void setEstado(EstadoLibro estado) {
        this.estado = estado;
    }

    
    
    public Libro(String titulo, String autor, String isbn, EstadoLibro estado) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.estado = estado;
    }

    @Override
    public boolean estaDisponible() {
        return this.estado == EstadoLibro.DISPONIBLE;
    }

    @Override
    public void prestar() {
        if(estaDisponible()){
            System.out.println("Disponible, lo puede prestar");
            this.estado = EstadoLibro.PRESTADO;
        } else {
            System.out.println("El libro no esta disponible");
            
        }
    }

    @Override
    public void devolver() {
       
            this.estado = EstadoLibro.DISPONIBLE;
        
    }
    
    
}


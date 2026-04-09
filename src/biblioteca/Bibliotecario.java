
package biblioteca;

public class Bibliotecario extends Persona {
    
    private String codigo;

    public Bibliotecario(String nombre, int edad, String codigo) {
        super(nombre, edad);
        setCodigo(codigo);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    
}

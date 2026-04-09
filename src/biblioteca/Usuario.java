
package biblioteca;

public class Usuario extends Persona {
    
    private String id;

    

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if(id == null || id.trim().isEmpty()){
            throw new IllegalArgumentException(" ID no valido");
        }
        this.id = id;
    }
    
    public Usuario(String nombre, int edad, String id) {
        super(nombre, edad);
        setId(id);
    }
    
}

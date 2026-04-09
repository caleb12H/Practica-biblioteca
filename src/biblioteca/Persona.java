
package biblioteca;


public abstract class Persona {
    
    private String nombre;
    private int edad;

    public String getNombre() {return nombre;}

    public void setNombre(String nombre) {
        
        if(nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException(" nombre no valido");
        }
        
        this.nombre = nombre;
    }

    public int getEdad() {return edad;}

    public void setEdad(int edad) {
        if(edad <= 0){
            throw new IllegalArgumentException(" edad no valido");   
        }
        this.edad = edad;
    }
    
    public  Persona(String nombre, int edad){
        setNombre(nombre);
        setEdad(edad);
    }
}

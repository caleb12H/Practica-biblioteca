
package biblioteca;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;


public class Biblioteca {
    
    static HashMap<String, Libro> libros = new HashMap<>();
    static HashMap<String, Usuario> usuarios = new HashMap<>();
    static ArrayList<Prestamo> prestados = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        mostrarMenu();
        System.out.println("Ingrese numeral: ");
        int option = sc.nextInt();
        switch(option ){
            case 1: 
                agregarLibro();
                break;
            case 2:
                agregarUsuario();
                break;
            case 3:
                prestarLibro();
                break;
            case 4: 
                devolverLibro();
                break;
            case 5:
                mostrarLibrosDisponibles();
                break;
            case 6:
                todosLosLibros();
                break;
            case 7:
                librosPrestados();
                break;
                    
        }
        
        
}

    public static void mostrarMenu(){
        System.out.println(
            "1. Agregar libro\n" +
            "2. Agregar usuario\n" +
            "3. Prestar libro\n" +
            "4. Devolver libro\n" +
            "5. Mostrar libros disponibles\n" +
            "6. Mostrar todos los libros\n" +
            "7. Mostrar préstamos\n");
        
    }
    
    public static void agregarLibro(){
        
        System.out.println("Ingrese titulo de libro: ");
        String nombre = sc.nextLine();
        System.out.println("Ingrese autor de libro: ");
        String autor = sc.nextLine();
        System.out.println("Ingrese ISBN de libro: ");
        String isbn = sc.nextLine();
        Libro nuevoLibro = new Libro(nombre, autor, isbn, EstadoLibro.DISPONIBLE);
        libros.put(isbn, nuevoLibro);
        System.out.println(">>> LIBRO AGREGADO <<<");
        System.out.println("\n");
        
    }
    
    public static void agregarUsuario(){
        while(true){
            try{
        System.out.println("Ingrese nombre de usuario: ");
        String nombre = sc.nextLine();
        System.out.println("Ingrese edad: ");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.println("Ingrese ID: ");
        String id = sc.nextLine();
        Usuario nuevoUsuario = new Usuario(nombre, edad, id);
        usuarios.put(id, nuevoUsuario);
        System.out.println(">>> USUARIO AGREGADO <<<");
        break;
        
            }catch(IllegalArgumentException | InputMismatchException e){
                System.out.println("Revise los datos: "+e.getMessage());
            }
        }
    }
    
    public static void prestarLibro(){
        Libro libroEncontrado = null;
        while(libroEncontrado == null){
        System.out.println("Ingrese ISBN de libro a pretar: ");
        String isbn = sc.nextLine();
        if(isbn.equalsIgnoreCase("salir")){
            System.out.println("Operacion cancelada");
             return; 
            } 
        libroEncontrado = libros.get(isbn);
        if(libroEncontrado == null){
            System.out.println("ISB no pertenece a ningun libro");
            continue;
            }else if(!libroEncontrado.estaDisponible()){
                System.out.println("Este libro ya ha sido prestado");
                libroEncontrado = null;
            }
        } 
        
        Usuario usuarioEncontrado = null;
        while(usuarioEncontrado == null){
            System.out.println("Ingrese ID de usuario que presta libro: ");
            String id = sc.nextLine();
            usuarioEncontrado = usuarios.get(id);
        }
        
        
       
         
        
            libroEncontrado.prestar();
            prestados.add(new Prestamo (usuarioEncontrado, libroEncontrado));
        
        
       
    }
    
    public static void devolverLibro(){
        System.out.println("Ingrese ISBN de libro a devolver: ");
        String isbn = sc.nextLine();
        Libro libroEncontrado = libros.get(isbn);
        if(libroEncontrado != null){
            libroEncontrado.devolver();
        }
    }
    
    public static void mostrarLibrosDisponibles(){
        libros.values().stream()
                .filter(l -> l.getEstado() == EstadoLibro.DISPONIBLE)
                .forEach(l -> System.out.println("Titulo: " + l.getTitulo()));
                
    }
    
    public static void todosLosLibros(){
        if(libros.isEmpty()){
            System.out.println("No hay libros registrados");
            return;
        }
        libros.values().stream()    
        .forEach(l -> System.out.println(l.getTitulo() + " | " + l.getAutor() + " | " + l.getEstado()));
                
    }
    
    public static void librosPrestados(){
        libros.values().stream()
                .filter(l -> l.getEstado() != EstadoLibro.DISPONIBLE)
                .forEach(l -> System.out.println("Titulo: " + l.getTitulo()));
                
    }
    
    
 
    public static void guardarLibros(){
        try{
            FileWriter fw = new FileWriter("libros.txt");
            for(Libro l : libros){
                fw.write(l.getCodigo()+ ","+c.getNombreCurso()+"\n");
                
            }
            fw.close();
            System.out.println("Guardado con exito");
        }catch(IOException e){
            System.out.println("Error al guardar" + e.getMessage());
        }
    }
    
    public static void cargarCursos(){
        try{
           Scanner sc = new Scanner(new File("cursos.txt"));
           while(sc.hasNextLine()){
               String linea = sc.nextLine();
               String [] datos = linea.split(",");
               int codigo = Integer.parseInt(datos[0]);
               String nombre = datos[1];
               Curso cursoCargado = new Curso();
               cursoCargado.setCodigo(codigo);
               cursoCargado.setNombreCurso(nombre);
               cursos.add(cursoCargado);
    
           }
        } catch(IOException e){
        System.out.println("No hay datos guardados aun");
         }
    }


}

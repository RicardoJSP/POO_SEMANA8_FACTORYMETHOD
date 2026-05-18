package factory;
import model.Libro;

public abstract class LibroFactory {
    public abstract Libro crearLibro(String titulo, String autor, String formato);

    public void registrarLibro (String titulo, String autor, String formato){
        Libro libro = crearLibro(titulo, autor, formato);
        System.out.println("Libro registrado");
        libro.mostrarInformacion();
    }
}

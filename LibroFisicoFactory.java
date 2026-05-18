package factory;
import model.Libro;
import model.LibroFisico;

public class LibroFisicoFactory extends LibroFactory {
    @Override
    public Libro crearLibro (String titulo, String autor, String formato){
        return new LibroFisico(titulo, autor, formato);
    }

}

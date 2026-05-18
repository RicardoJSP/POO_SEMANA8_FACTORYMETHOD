package factory;
import model.Libro;
import model.LibroDigital;

public class LibroDigitalFactory extends LibroFactory {
    @Override
    public Libro crearLibro(String titulo, String autor, String tipoArchivo){
        return new LibroDigital (titulo, autor, tipoArchivo);
    }
}

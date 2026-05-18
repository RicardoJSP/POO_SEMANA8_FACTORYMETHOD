package factory;
import model.Libro;
import model.AudioLibro;

public class AudioLibroFactory extends LibroFactory {
    @Override
    public Libro crearLibro(String titulo, String autor, String duracionHoras){
        return new AudioLibro(titulo, autor, Double.parseDouble(duracionHoras));
    }
}

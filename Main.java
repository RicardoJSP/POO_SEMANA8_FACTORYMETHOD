import factory.LibroFactory;
import factory.AudioLibroFactory;
import factory.LibroDigitalFactory;
import factory.LibroFisicoFactory;

public class Main {
    public static void main(String[] args) {

       //Fabrica de Libros fisicos:
       LibroFactory fabrica1 = new LibroFisicoFactory();
       fabrica1.registrarLibro("POO", "IACC", "Estante A1");


       //Fabrica de libros digitales:
       LibroFactory fabrica2 = new LibroDigitalFactory();
       fabrica2.registrarLibro("Java avanzado", "ORACLE", "PDF");

       //Fabrica de Audio libros:
       LibroFactory fabrica3 = new AudioLibroFactory();
       fabrica3.registrarLibro("Programacion Web 1", "IACC", "8.0");
    }
}

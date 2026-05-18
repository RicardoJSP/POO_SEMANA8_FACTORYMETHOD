package model;

public class LibroFisico implements Libro {
   private String titulo;
   private String autor;
   private String ubicacionEstante;

   public LibroFisico (String titulo, String autor, String ubicacionEstante) {
       this.titulo = titulo;
       this.autor = autor;
       this.ubicacionEstante = ubicacionEstante;
   }

    @Override
   public String getTitulo() {
       return titulo;
   }

    @Override
    public String getAutor() {
        return autor;
    }

    @Override
    public String getFormato() {
       return "Fisico";
    }

    public void mostrarInformacion() {
        System.out.println("Título: " + this.titulo);
        System.out.println("Autor: " + this.autor);
        System.out.println("Formato: " + this.getFormato());
        System.out.println("Ubicación: " + this.ubicacionEstante);
    }
}

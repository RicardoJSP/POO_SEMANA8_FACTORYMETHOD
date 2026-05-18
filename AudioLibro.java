package model;

public class AudioLibro implements Libro {
    private String titulo;
    private String autor;
    private double duracionHoras;

    public AudioLibro (String titulo, String autor, double duracionHoras) {
        this.titulo = titulo;
        this.autor = autor;
        this.duracionHoras = duracionHoras;
    }

    @Override
    public String getTitulo(){
        return titulo;
    }

    @Override
    public String getAutor(){
        return autor;
    }

    public String getFormato() {
        return "Audio";
    }

    public void mostrarInformacion() {
        System.out.println("Título: " + this.titulo);
        System.out.println("Autor: " + this.autor);
        System.out.println("Formato: " + this.getFormato());
        System.out.println("Duración: " + this.duracionHoras);
    }
}

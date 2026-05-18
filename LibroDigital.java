package model;

public class LibroDigital implements Libro {
    private String titulo;
    private String autor;
    private String tipoArchivo;

    public LibroDigital (String titulo, String autor, String tipoArchivo) {
        this.titulo = titulo;
        this.autor = autor;
        this.tipoArchivo = tipoArchivo;
    }

    @Override
    public String getTitulo(){
        return titulo;
    }

    @Override
    public String getAutor(){
        return autor;
    }

    @Override
    public String getFormato(){
        return "Digital";
    }

    public void mostrarInformacion() {
        System.out.println("Título: " + this.titulo);
        System.out.println("Autor: " + this.autor);
        System.out.println("Formato: " + this.getFormato());
        System.out.println("Tipo Archivo (PDF, DOCX, EPUB: " + this.tipoArchivo);
    }
}

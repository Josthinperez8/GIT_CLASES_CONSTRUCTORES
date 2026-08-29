/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author josth
 */
public class Libro {

    private String titulo;
    private Autor autor;
    private int añoPublicacion;

    public Libro(String titulo, Autor autor, int añoPublicacion) {

        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException(
                    "El título no puede estar vacío."
            );
        }

        this.titulo = titulo;
        this.autor = autor;
        this.añoPublicacion = añoPublicacion;
    }

    public Libro(String titulo) {
        this(titulo, null, 0);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public int getAñoPublicacion() {
        return añoPublicacion;
    }

    public void setAñoPublicacion(int añoPublicacion) {
        this.añoPublicacion = añoPublicacion;
    }

    public void mostrarInformacion() {

        System.out.println("Título: " + titulo);

        if (autor != null) {
            System.out.println("Autor: " + autor.getNombre());
        } else {
            System.out.println("Autor: No registrado");
        }

        if (añoPublicacion > 0) {
            System.out.println(
                    "Año de publicación: " + añoPublicacion
            );
        } else {
            System.out.println(
                    "Año de publicación: No registrado"
            );
        }
    }

    @Override
    public String toString() {

        String nombreAutor;

        if (autor != null) {
            nombreAutor = autor.getNombre();
        } else {
            nombreAutor = "No registrado";
        }

        return "Libro{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + nombreAutor + '\'' +
                ", añoPublicacion=" + añoPublicacion +
                '}';
    }
}
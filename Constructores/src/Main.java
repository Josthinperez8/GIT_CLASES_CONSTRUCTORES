/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author josth
 */
public class Main {

    public static void main(String[] args) {

        Autor autor = new Autor(
                "Gabriel García Márquez",
                "Colombiana"
        );

        Libro libro = new Libro(
                "Cien años de soledad",
                autor,
                1967
        );

        Biblioteca biblioteca = new Biblioteca(
                "Biblioteca Central"
        );

        biblioteca.agregarLibro(libro);

        biblioteca.mostrarLibros();
    }
}
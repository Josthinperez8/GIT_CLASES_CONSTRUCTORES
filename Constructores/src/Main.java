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

        Autor autor1 = new Autor(
                "Gabriel García Márquez",
                "Colombiana"
        );

        Autor autor2 = new Autor(
                "J. K. Rowling",
                "Británica"
        );

        Libro libro1 = new Libro(
                "Cien años de soledad",
                autor1,
                1967
        );

        Libro libro2 = new Libro(
                "Harry Potter y la piedra filosofal",
                autor2,
                1997
        );

        Libro libro3 = new Libro(
                "Libro pendiente de completar"
        );

        Biblioteca biblioteca = new Biblioteca(
                "Biblioteca Central"
        );

        biblioteca.agregarLibro(libro1);
        biblioteca.agregarLibro(libro2);
        biblioteca.agregarLibro(libro3);

        System.out.println(
                "Biblioteca: " + biblioteca.getNombre()
        );

        System.out.println();

        biblioteca.mostrarLibros();
    }
}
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

        Libro libro = new Libro(
                "Cien años de soledad",
                "Gabriel García Márquez",
                1967
        );

        Autor autor = new Autor(
                "Gabriel García Márquez",
                "Colombiana"
        );

        Biblioteca biblioteca = new Biblioteca(
                "Biblioteca Central"
        );

        libro.mostrarInformacion();

        System.out.println();

        autor.mostrarInformacion();

        System.out.println();

        System.out.println(
                "Biblioteca: " + biblioteca.getNombre()
        );
    }
}
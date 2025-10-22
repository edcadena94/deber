package com.erick.PruebaP3;

public class Main {

    public static void main(String[] args) {

        // Creamos un sistema de entretenimiento
        SistemaEntretenimiento sistema = new SistemaEntretenimiento();
        sistema.reproducirMusica(); // Reproduce música

        // Creamos un proxy de imagen
        ImagenProxy imagen = new ImagenProxy();
        imagen.mostrarImagen(); // Muestra una imagen simulada

        // Fin del programa
        System.out.println("Programa ejecutado correctamente. ¡Todo funcionando!");
    }
}
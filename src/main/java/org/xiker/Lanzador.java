package org.xiker;

/**
 * Clase lanzadora para la aplicación.
 * Sirve como punto de entrada alternativo para evitar problemas con JavaFX en
 * ciertos entornos.
 *
 * @author xiker
 */
public class Lanzador {
    /**
     * Método principal que delega la ejecución a la clase Main.
     *
     * @param args Argumentos de la línea de comandos.
     */
    public static void main(String[] args) {
        Main.main(args);
    }
}

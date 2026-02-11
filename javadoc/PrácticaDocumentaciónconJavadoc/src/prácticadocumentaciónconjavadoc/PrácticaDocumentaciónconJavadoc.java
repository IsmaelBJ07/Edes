
package prácticadocumentaciónconjavadoc;
public class PrácticaDocumentaciónconJavadoc 
{
    /**
     * Método principal para probar la funcionalidad de la clase Car.
     * Crea una instancia de un coche e imprime su descripción en la consola.
     * * @param args Argumentos de la línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        Car car = new Car("Toyota", "Corolla", 2025, 26800);
        System.out.println(car);
    }
}
package prácticadocumentaciónconjavadoc;

/**
 * Representa un vehículo de tipo coche.
 * Esta clase almacena información básica sobre el coche, incluyendo su marca,
 * modelo, año de fabricación y precio.
 * * <p>Permite acceder y modificar estos atributos, así como obtener una descripción
 * textual del vehículo.</p>
 * * @author Tu Nombre
 * @version 1.0
 */
public class Car {

    /**
     * La marca o fabricante del coche (ej. Toyota, Ford).
     */
    private String make;

    /**
     * El modelo específico del coche (ej. Corolla, Mustang).
     */
    private String model;

    /**
     * El año de fabricación del coche.
     */
    private int year;

    /**
     * El precio actual del coche en formato decimal.
     */
    private double price;

    /**
     * Constructor para inicializar un nuevo objeto Car.
     * * @param make  La marca del coche.
     * @param model El modelo del coche.
     * @param year  El año de fabricación.
     * @param price El precio del coche.
     */
    public Car(String make, String model, int year, double price) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.price = price;
    }

    /**
     * Obtiene la marca del coche.
     * * @return Un String que representa la marca del coche.
     */
    public String getMake() {
        return make;
    }

    /**
     * Establece o modifica la marca del coche.
     * * @param make La nueva marca a asignar.
     */
    public void setMake(String make) {
        this.make = make;
    }

    /**
     * Obtiene el modelo del coche.
     * * @return Un String con el modelo del coche.
     */
    public String getModel() {
        return model;
    }

    /**
     * Establece o modifica el modelo del coche.
     * * @param model El nuevo modelo a asignar.
     */
    public void setModel(String model) {
        this.model = model;
    }

    /**
     * Obtiene el año de fabricación.
     * * @return Un entero con el año del coche.
     */
    public int getYear() {
        return year;
    }

    /**
     * Establece o modifica el año de fabricación.
     * * @param year El nuevo año a asignar.
     */
    public void setYear(int year) {
        this.year = year;
    }

    /**
     * Obtiene el precio del coche.
     * * @return Un valor double con el precio.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Establece o modifica el precio del coche.
     * * @param price El nuevo precio a asignar.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Genera una descripción legible del coche combinando sus atributos.
     * * <p>Ejemplo de salida: "The car is a 2025 Toyota Corolla priced at $26800.0"</p>
     * * @return Una frase describiendo el coche con año, marca, modelo y precio.
     */
    public String carDescription() {
        return "The car is a " + year + " " + make + " " + model + " priced at $" + price;
    }

    /**
     * Devuelve la representación en cadena del objeto Car.
     * Sobrescribe el método toString predeterminado utilizando {@link #carDescription()}.
     * * @return La descripción completa del coche.
     */
    @Override
    public String toString() {
        return carDescription();
    }
}
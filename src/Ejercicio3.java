public class Ejercicio3 {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    // Este método permite que el producto se imprima bonito en la consola
    @Override
    public String toString() {
        return nombre + " ($" + precio + ")";
    }
}
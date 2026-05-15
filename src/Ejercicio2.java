import java.util.ArrayList;
import java.util.Collections;

public class Ejercicio2 {
    public static void main(String[] args) {

        // 1. Crear el ArrayList de tipo String (texto)
        ArrayList<String> nombres = new ArrayList<>();

        // 2. Agregar nombres en desorden
        nombres.add("Valeria");
        nombres.add("Carlos");
        nombres.add("Andres");
        nombres.add("Zoe");
        nombres.add("Maria");

        // Mostrar la lista original
        System.out.println("Lista original: " + nombres);

        // 3. Ordenar el ArrayList alfabéticamente (de la A a la Z)
        Collections.sort(nombres);

        // Mostrar la lista ordenada
        System.out.println("Lista ordenada: " + nombres);
    }
}

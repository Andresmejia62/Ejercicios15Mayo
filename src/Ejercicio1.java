import java.util.ArrayList;
import java.util.Collections;

public class Ejercicio1 {
    public static void main(String[] args) {

        // 1. Crear el ArrayList (usamos Integer en lugar de int)
        ArrayList<Integer> numeros = new ArrayList<>();

        // 2. Agregar 5 números desordenados
        numeros.add(45);
        numeros.add(12);
        numeros.add(89);
        numeros.add(3);
        numeros.add(27);

        // Mostrar la lista original
        System.out.println("Lista original: " + numeros);

        // 3. Ordenar el ArrayList de menor a mayor
        Collections.sort(numeros);

        // Mostrar la lista ordenada
        System.out.println("Lista ordenada: " + numeros);
    }
}
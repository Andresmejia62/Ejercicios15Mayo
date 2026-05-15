import java.util.ArrayList;
import java.util.Collections;

public class Ejercicio3 {
    public static void main(String[] args) {

        // 1. Crear el ArrayList
        ArrayList<Integer> numeros = new ArrayList<>();

        // 2. Agregar números desordenados
        numeros.add(45);
        numeros.add(12);
        numeros.add(89);
        numeros.add(3);
        numeros.add(27);

        // Mostrar la lista original
        System.out.println("Lista original: " + numeros);

        // 3. Ordenar el ArrayList de mayor a menor (descendente)
        Collections.sort(numeros, Collections.reverseOrder());

        // Mostrar la lista ordenada
        System.out.println("Lista ordenada (descendente): " + numeros);
    }
}
import java.util.LinkedList;

public class Ejercicio1 {
    public static void main(String[] args) {

        // 1. Crear el LinkedList de números enteros (Integer)
        LinkedList<Integer> numeros = new LinkedList<>();

        // 2. Agregar elementos a la lista
        numeros.add(15);
        numeros.add(30);
        numeros.add(45);
        numeros.add(60);
        numeros.add(75);

        // 3. Mostrar todos los elementos de golpe (como lo hacíamos con ArrayList)
        System.out.println("Lista completa: " + numeros);

        // 4. Mostrar todos los elementos uno por uno usando un bucle "for-each"
        System.out.println("\nMostrando elemento por elemento:");
        for (Integer numero : numeros) {
            System.out.println("- " + numero);
        }
    }
}
import java.util.LinkedList;

public class Ejercicio2{
    public static void main(String[] args) {

        // 1. Crear el LinkedList de tipo String
        LinkedList<String> nombres = new LinkedList<>();

        // 2. Agregar algunos nombres iniciales a la lista
        nombres.add("Carlos");
        nombres.add("Maria");
        nombres.add("Valeria");

        System.out.println("Lista inicial: " + nombres);

        // 3. Agregar un nombre al INICIO de la lista
        nombres.addFirst("Ana");
        System.out.println("Después de agregar al inicio: " + nombres);

        // 4. Agregar un nombre al FINAL de la lista
        nombres.addLast("Zoe");
        System.out.println("Después de agregar al final: " + nombres);
    }
}
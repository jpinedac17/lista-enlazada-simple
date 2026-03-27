package umg.edu.gt.listasenlazadas.retos;

import umg.edu.gt.listasenlazadas.simple.SinglyLinkedList;

/**
 * Laboratorio de retos para obligar a extender el codigo base de las estructuras.
 *
 * Cada reto depende de un metodo nuevo que debe implementarse directamente
 * en la clase de estructura correspondiente.
 */
public final class LinkedListChallenges {

    private LinkedListChallenges() {
    }

    public static void run() {
        System.out.println("=== RETOS DE IMPLEMENTACION ===");
        challenge1CountOccurrences();
        System.out.println();
    }

    private static void challenge1CountOccurrences() {
        SinglyLinkedList<String> eventos = new SinglyLinkedList<>();
        eventos.addLast("LOGIN");
        eventos.addLast("CLICK");
        eventos.addLast("LOGIN");
        eventos.addLast("SCROLL");
        eventos.addLast("LOGIN");

        System.out.println("Reto 1 - Analitica de eventos (lista simple)");
        System.out.println("Eventos: " + eventos);
        try {
            int totalLogins = eventos.countOccurrences("LOGIN");
            System.out.println("Resultado esperado para LOGIN: 3");
            System.out.println("Resultado obtenido: " + totalLogins);
        } catch (UnsupportedOperationException ex) {
            System.out.println(ex.getMessage());
        }

        // Reto 2
        System.out.println();
        System.out.println("Reto 2 - Limpiar y retornar total de nodos eliminados");
        int nodosDelete = eventos.clean();
        System.out.println("Total de nodos eliminados: " + nodosDelete);
        System.out.println("Eventos: " + eventos + " size: " + eventos.size());
        
        System.out.println();

        // Reto 3
        SinglyLinkedList<Integer> numeros = new SinglyLinkedList<>();
        numeros.addLast(2);
        numeros.addLast(4);
        numeros.addLast(5);
        numeros.addLast(6);
        System.out.println("Reto 3 - Invertir la lista");
        System.out.println("Lista original: " + numeros);
        numeros.reverseInPlace();
        System.out.println("Lista invertida: " + numeros);
        System.out.println("");

        // Reto 4
        SinglyLinkedList<String> duplicados = new SinglyLinkedList<>();
        duplicados.addLast("A");
        duplicados.addLast("B");
        duplicados.addLast("A");
        duplicados.addLast("C");
        duplicados.addLast("B");
        duplicados.addLast("D");
        System.out.println("Reto 4 - Eliminar duplicados");
        System.out.println("Lista original: " + duplicados);
        int totalDuplicados = duplicados.removeDuplicates();
        System.out.println("Lista sin duplicados: " + duplicados);
        System.out.println("Total de duplicados eliminados: " + totalDuplicados);
    }

}

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Iniciando teste da Fila ---");

        // 1. Crie uma fila de tamanho 5
        Fila minhaFila = new Fila(5);
        System.out.println("Fila com capacidade 5 criada.");
        System.out.println("A fila está vazia? " + minhaFila.isEmpty()); // Deve retornar true

        System.out.println("\n--- Inserindo elementos ---");
        // 2. Insira três valores
        minhaFila.enqueue(10);
        System.out.println("Inserido valor 10.");
        minhaFila.enqueue(20);
        System.out.println("Inserido valor 20.");
        minhaFila.enqueue(30);
        System.out.println("Inserido valor 30.");

        System.out.println("A fila está vazia? " + minhaFila.isEmpty()); // Deve retornar false

        System.out.println("\n--- Consultando o primeiro elemento ---");
        // 3. Exiba o primeiro elemento
        // Deve ser 10, pois foi o primeiro a entrar (FIFO)
        System.out.println("Primeiro elemento (peek): " + minhaFila.peek());
        System.out.println("\n--- Removendo todos os elementos ---");
        // 4. Remova todos os elementos mostrando a saída no console
        // A ordem de remoção deve ser 10, 20, 30
        while (!minhaFila.isEmpty()) {
            System.out.println("Removendo (dequeue): " + minhaFila.dequeue());
        }

        System.out.println("\n--- Verificação final ---");
        System.out.println("A fila está vazia agora? " + minhaFila.isEmpty()); // Deve retornar true
    }
    
}

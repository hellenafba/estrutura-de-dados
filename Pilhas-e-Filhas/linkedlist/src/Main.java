public class Main {
    public static void main(String[] args) {
        System.out.println("--- Exemplo de Pilha ---");
        Pilha<Integer> minhaPilha = new Pilha<>();
        minhaPilha.empilhar(10);
        minhaPilha.empilhar(20);
        minhaPilha.empilhar(30);

        System.out.println("Tamanho da pilha: " + minhaPilha.tamanho());

        System.out.println("Desempilhando: " + minhaPilha.desempilhar()); // Saída: 30
        System.out.println("Desempilhando: " + minhaPilha.desempilhar()); // Saída: 20

        System.out.println("A pilha está vazia? " + minhaPilha.estaVazia());
        System.out.println("Tamanho da pilha: " + minhaPilha.tamanho());

        System.out.println("\n--- Exemplo de Fila ---");
        // Exemplo com a Fila
        Fila<String> minhaFila = new Fila<>();
        minhaFila.enfileirar("Primeiro");
        minhaFila.enfileirar("Segundo");
        minhaFila.enfileirar("Terceiro");

        System.out.println("Tamanho da fila: " + minhaFila.tamanho());

        System.out.println("Desenfileirando: " + minhaFila.desenfileirar()); // Saída: Primeiro
        System.out.println("Desenfileirando: " + minhaFila.desenfileirar()); // Saída: Segundo

        System.out.println("A fila está vazia? " + minhaFila.estaVazia());
        System.out.println("Tamanho da fila: " + minhaFila.tamanho());
    }
}

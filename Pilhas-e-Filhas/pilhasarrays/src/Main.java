public class Main {
    public static void main(String[] args) {
        // 1. Crie uma pilha de tamanho 5
        Pilha minhaPilha = new Pilha(5);
        System.out.println("Pilha com capacidade 5 criada.");
        System.out.println("A pilha está vazia? " + minhaPilha.isEmpty()); // Deve retornar true

        System.out.println("\n--- Inserindo elementos ---");
        // 2. Insira três valores
        minhaPilha.push(10);
        System.out.println("Inserido valor 10.");
        minhaPilha.push(20);
        System.out.println("Inserido valor 20.");
        minhaPilha.push(30);
        System.out.println("Inserido valor 30.");
        
        System.out.println("A pilha está vazia? " + minhaPilha.isEmpty()); // Deve retornar false

        System.out.println("\n--- Consultando o topo ---");
        // 3. Exiba o elemento do topo
        System.out.println("Elemento no topo (peek): " + minhaPilha.peek()); // Deve ser 30

        System.out.println("\n--- Removendo todos os elementos ---");
        // 4. Remova todos os elementos mostrando a saída no console
        while (!minhaPilha.isEmpty()) {
            System.out.println("Removendo (pop): " + minhaPilha.pop());
        }

        System.out.println("\n--- Verificação final ---");
        System.out.println("A pilha está vazia agora? " + minhaPilha.isEmpty()); // Deve retornar true
    }
}

import java.util.LinkedList;

public class Pilha <T>{
    private final LinkedList<T> elementos = new LinkedList<>();
    
    public void empilhar(T elemento) {
        elementos.addFirst(elemento);
    }

    public T desempilhar() {
        if (estaVazia()) {
            throw new IllegalStateException("A pilha está vazia.");
        }
        return elementos.removeFirst();
    }

    public boolean estaVazia() {
        return elementos.isEmpty();
    }
    public int tamanho() {
        return elementos.size();
    }
}


import java.util.NoSuchElementException;

public class Pilha {
    private final int[] elementos;
    private int topo;

    public Pilha(int capacidade) {
        
        this.elementos = new int[capacidade];
        this.topo = -1;
    }

    public void push(int valor) {
        if (topo == elementos.length - 1) {
            throw new RuntimeException("Pilha cheia");
        }
        elementos[++topo] = valor;
    }
    public int pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Pilha vazia");
        }
        int valorDoTopo = elementos[topo--];
        return valorDoTopo;
    }
    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Pilha vazia");
        }
        return elementos[topo];
    }

    public boolean isEmpty() {
        return topo == -1;
    }
}

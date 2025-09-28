public class Fila {
    private final int[] elementos;
    private final int capacidade;
    private int inicio;
    private int fim;
    private int tamanhoAtual;

    public Fila(int capacidade) {
        this.capacidade = capacidade;
        this.elementos = new int[capacidade];
        this.inicio = 0;
        this.fim = 0;
        this.tamanhoAtual = 0;
    }
    public void enqueue(int valor){
        if(isFull()){
            throw new IllegalStateException("Fila cheia");
        }
        elementos[fim] = valor;
        fim = (fim + 1) % capacidade;
        tamanhoAtual++;
    }
    public int dequeue(){
        if(isEmpty()){
            throw new IllegalStateException("Fila vazia");
        }
        int valorInicio = elementos[inicio];
        inicio = (inicio + 1) % capacidade;
        tamanhoAtual--;
        return valorInicio;
    }
    public int peek(){
        if(isEmpty()){
            throw new IllegalStateException("Fila vazia");
        }
        return elementos[inicio];
    }
    public boolean isEmpty(){
        return tamanhoAtual == 0;
    }
    public boolean isFull(){
        return tamanhoAtual == capacidade;
    }
    
}

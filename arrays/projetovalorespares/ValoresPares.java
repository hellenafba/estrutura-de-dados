import java.util.Scanner;
public class ValoresPares{

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] vetor = new int[10];

        for (int i = 0; i < vetor.length; i++){
            System.out.println("Digite o valor inteiro: ");

            vetor[i] = scanner.nextInt();
        }

        System.out.println("Valores pares no vetor");
        for (int valor : vetor){
            if (valor % 2 == 0){
                System.out.println(valor);
            }
        }


    }
}
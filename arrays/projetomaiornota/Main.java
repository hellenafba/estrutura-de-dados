
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double notaAlunos[] = new double[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite a nota do aluno: ");
            notaAlunos[i] = scanner.nextDouble();
        }

        double maiorNota = notaAlunos[0];
        for (int i = 1; i < notaAlunos.length; i++){
            if (notaAlunos[i] > maiorNota){
                maiorNota = notaAlunos[i];
            }
        }

        System.out.println("A maior nota é: "+ maiorNota);
    }
}

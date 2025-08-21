
import java.util.Scanner;


public class MaiorIdade{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int idades[] = new int[10];

        for (int i = 0; i < 10; i++){
            System.out.println("Digite idade: ");
            idades[i]=scanner.nextInt();
        }

        System.out.println("Idades maiores que 18:");
        for (int idade : idades){
            if (idade > 18){
                System.out.println(idade);
            }
        }
    }
}
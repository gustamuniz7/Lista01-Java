import java.util.List;
import java.util.Scanner;

public class Exc05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um número de 1 a 7");
        int numero = scanner.nextInt();

        String[] dias = {"Segunda", "Terça", "Quarta", "Quinta", "Sexta", "Sábado", "Domingo"};

        if (numero > 7 || numero < 1){
            System.out.println("Número Incorreto");
        }

        if (numero == 1){
            System.out.println(dias[0]);
        } else if (numero == 2) {
            System.out.println(dias[1]);
        } else if (numero == 3) {
            System.out.println(dias[2]);
        } else if (numero == 4) {
            System.out.println(dias[3]);
        } else if (numero == 5) {
            System.out.println(dias[4]);
        } else if (numero == 6) {
            System.out.println(dias[5]);
        } else if (numero == 7){
            System.out.println(dias[6]);
        }
    }
}

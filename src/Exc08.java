import java.util.Scanner;

public class Exc08 {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            String palavra = sc.nextLine();
            String invertida = "";

            for (int i = palavra.length() - 1; i >= 0; i--) {
                invertida += palavra.charAt(i);
            }

            if (palavra.equalsIgnoreCase(invertida)) {
                System.out.println("É palíndromo");
            } else {
                System.out.println("Não é palíndromo");
            }
        }
    }


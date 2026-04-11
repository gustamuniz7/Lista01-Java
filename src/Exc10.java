import java.util.Scanner;

public class Exc10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String texto = sc.nextLine().toLowerCase();

        int vogais = 0, consoantes = 0, espacos = 0;

        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);

            if (c == ' ') {
                espacos++;
            } else if ("aeiou".indexOf(c) != -1) {
                vogais++;
            } else if (c >= 'a' && c <= 'z') {
                consoantes++;
            }
        }

        System.out.println("Vogais: " + vogais);
        System.out.println("Consoantes: " + consoantes);
        System.out.println("Espaços: " + espacos);
    }
}

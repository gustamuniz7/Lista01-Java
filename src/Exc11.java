import java.util.Scanner;

public class Exc11 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            String p1 = sc.nextLine();
            String p2 = sc.nextLine();


            if (p1.compareToIgnoreCase(p2) < 0) {
                System.out.println(p1);
                System.out.println(p2);
            } else {
                System.out.println(p2);
                System.out.println(p1);
            }


            if (p1.length() > p2.length()) {
                System.out.println("Maior: " + p1);
            } else if (p2.length() > p1.length()) {
                System.out.println("Maior: " + p2);
            } else {
                System.out.println("Mesma quantidade de caracteres");
            }

            sc.close();
        }
    }


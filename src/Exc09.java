import java.util.Scanner;

public class Exc09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double raio = sc.nextDouble();
        double area = Math.PI * raio * raio;

        System.out.println(Math.round(area));
    }
}

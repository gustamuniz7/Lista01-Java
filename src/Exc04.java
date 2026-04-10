import java.util.Scanner;

public class Exc04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int distancia = scanner.nextInt();
        int km = distancia * 1609;

        System.out.println("Distância em KM " + km +  "km");
    }
}

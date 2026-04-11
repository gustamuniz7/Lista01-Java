import java.util.Scanner;

public class Exc12 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int km = sc.nextInt();
            int litros = sc.nextInt();

            int totalKm = 0, totalLitros = 0;

            while (km != 0 && litros != 0) {
                System.out.println((double) km / litros);

                totalKm += km;
                totalLitros += litros;

                System.out.println((double) totalKm / totalLitros);

                km = sc.nextInt();
                litros = sc.nextInt();
            }

            sc.close();
        }
    }


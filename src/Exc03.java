import java.util.Scanner;

public class Exc03 {
    public static boolean ehPrimo(int num){
        if (num <= 1){
            return false;
        }

        for(int i = 2; i < num; i++){
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        for (int i = 0; i < n; i++){
            if (ehPrimo(i)){
                System.out.println(i + " ");
            }
        }

        sc.close();
    }
}

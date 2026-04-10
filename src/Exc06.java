public class Exc06 {
    public static void main(String[] args) {
        int produtosInt = 1;
        float produtosFloat = 1;
        for (int i = 15; i <= 30; i++){
            if (i % 2 != 0){
                produtosInt *= i;
                produtosFloat *= i;

                System.out.println(i + " Produto inteiro " + produtosInt + " Produto float " + produtosFloat);
            }
        }
    }
}

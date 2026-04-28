// Nome: Lucas Augusto Cavalcante de Paula
public class App {

    public static double calcularMedia(int[] numeros) {
        int soma = 0;

        for (int i = 0; i < numeros.length; i++) {
            soma += numeros[i];
        }

        return (double) soma / numeros.length;
    }

    public static void main(String[] args) {

        int[] numeros1 = {5, 10, 15, 20};
        System.out.printf("Média: %.2f\n", calcularMedia(numeros1));

        int[] numeros2 = {1, 2, 3};
        System.out.printf("Média: %.2f\n", calcularMedia(numeros2));

        int[] numeros3 = {10, 7, 3};
        System.out.printf("Média: %.2f\n", calcularMedia(numeros3));
    }
}
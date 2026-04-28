// Nome: Lucas Augusto Cavalcante de Paula
public class App {

    public static int contarPares(int[] numeros) {
        int contador = 0;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                contador++;
            }
        }

        return contador;
    }

    public static void main(String[] args) {

        int[] numeros1 = {1, 2, 3, 4, 5, 6};
        System.out.println("Quantidade de pares: " + contarPares(numeros1));

        int[] numeros2 = {10, 20, 30};
        System.out.println("Quantidade de pares: " + contarPares(numeros2));

        int[] numeros3 = {1, 3, 5, 7};
        System.out.println("Quantidade de pares: " + contarPares(numeros3));
    }
}
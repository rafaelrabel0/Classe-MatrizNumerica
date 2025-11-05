public class Main {

    public static void main(String[] args) {

        System.out.println("--- Teste 1: Construtor Padrão ---");
        MatrizNumerica matrizPadrao = new MatrizNumerica();
        matrizPadrao.imprimirMatriz();

        System.out.println("Diagonal principal > 0? " + matrizPadrao.verificarDiagonal(0));
        System.out.println("Diagonal principal > -1? " + matrizPadrao.verificarDiagonal(-1));

        System.out.println("\n--- Teste 2: Construtor Parametrizado ---");

        int[][] dadosMatrizA = {
                { 10, 2, 3 },
                { 4, 8, 6 },
                { 7, 8, 5 }
        };

        MatrizNumerica matrizA = new MatrizNumerica("Matriz Identidade (Teste)", dadosMatrizA);
        matrizA.imprimirMatriz();

        System.out.println("Diagonal principal > 4? " + matrizA.verificarDiagonal(4));
        System.out.println("Diagonal principal > 5? " + matrizA.verificarDiagonal(5));
        System.out.println("Diagonal principal > 10? " + matrizA.verificarDiagonal(10));
    }
}
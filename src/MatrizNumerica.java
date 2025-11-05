public class MatrizNumerica {

    private String nomeMatriz;
    private int[][] matrizNumeros;

    public MatrizNumerica() {
        this.nomeMatriz = "Matriz Desconhecida";
        this.matrizNumeros = new int[3][3];
    }

    public MatrizNumerica(String nomeMatriz, int[][] matrizNumeros) {
        this.nomeMatriz = nomeMatriz;
        this.matrizNumeros = matrizNumeros;
    }

    public void imprimirMatriz() {
        System.out.println("Matriz: " + this.nomeMatriz);

        if (matrizNumeros == null) {
            System.out.println("Matriz nula.");
            return;
        }

        for (int i = 0; i < matrizNumeros.length; i++) {
            if (matrizNumeros[i] == null) {
                System.out.println("[ Linha " + (i + 1) + " nula ]");
                continue;
            }
            for (int j = 0; j < matrizNumeros[i].length; j++) {
                System.out.print(matrizNumeros[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public boolean verificarDiagonal(int valorMinimo) {
        if (matrizNumeros == null || matrizNumeros.length == 0 || matrizNumeros[0] == null) {
            return false;
        }

        int tamanhoDiagonal = Math.min(matrizNumeros.length, matrizNumeros[0].length);

        for (int i = 0; i < tamanhoDiagonal; i++) {
            if (matrizNumeros[i][i] <= valorMinimo) {
                return false;
            }
        }

        return true;
    }
}
public class ordenacao2 {
    public static void main(String[] args) {
        new ordenacao2();
    }

    public ordenacao2() {
        int[] numeros = {5, 2 ,9, 1, 5, 6};
        System.out.println("Vetor desordenado - numeros interios: ");
        visualizar(numeros);
        insertionSort(numeros);
        double[] notas = {10, 5.5, 3.8, 4.75, 9.99, 1, 0.5};
        System.out.println("Vetor desordenado - numeros interios: ");
        visualizar(notas);
        insertionSort(notas);

    }
//int
    public void insertionSort(int[] vetor) {
        int numeroElementos = vetor.length;
        for (int i = 1; i < numeroElementos; i++) {
            int numeroEmOrdenacao = vetor[i];
            int j = i - 1;
            while (j >= 0 && vetor[j] > numeroEmOrdenacao) {
                vetor[j+1] = vetor[j];
                j--;
            }
            vetor[j+1] = numeroEmOrdenacao;
            visualizar(vetor);
        }
    }
    //double
    public void insertionSort(double[] vetor) {
        int numeroElementos = vetor.length;
        for (int i = 1; i < numeroElementos; i++) {
            double numeroEmOrdenacao = vetor[i];
            int j = i - 1;
            while (j >= 0 && vetor[j] > numeroEmOrdenacao) {
                vetor[j+1] = vetor[j];
                j--;
            }
            vetor[j+1] = numeroEmOrdenacao;
            visualizar(vetor);
        }
    }

    public void visualizar(int numeros[]) {
        for (int num: numeros) {
            System.out.print(num + "  ");
        }
        System.out.println();
    }
//sobrecarregar metodo
    public void visualizar(double numeros[]) {
        for (double num: numeros) {
            System.out.print(num + "  ");
        }
        System.out.println();
    }
 /*   public void visualizar(int numeros[]) {
        for (int index = 0; index < numeros.length; index++) {
            System.out.print(numeros[index] + "  ");
        }
        System.out.println();
    }
*/

}

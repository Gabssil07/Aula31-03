public class ordernacao3 {
    public static void main(String[] args) {
        new ordernacao3();
    }

    ordernacao3() {
        double v[] = {4.5, 45.8, 2.2, 99.9, 6.3, 2.3, -5.6, 1.2, 78.3, 39.4, 0.5, 4.3, 0.1, 54.7};       
        System.out.println("Vetor desordenado v[]:");
        visualizar(v);        
        selectionSort(v);
        int numeros [] = {4, 2, 10, 123, -3, 32, 0, 34, 12, 91, 45, 3, 21, 87, 8};
        selectionSortInvertido(numeros);
        System.out.println("Vetor int ordenado (decrescente):");
        visualizar(numeros);
    }


    public void selectionSort(double vetor[]) {
        for (int i = 0; i < vetor.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < vetor.length; j++) {
                if (vetor[j] < vetor[min]) min = j;  
            }
            double temp = vetor[i];
            vetor[i] = vetor[min];
            vetor[min] = temp;
        } 
    }

   
    public void selectionSortInvertido(int vetor[]) {
        for (int i = 0; i < vetor.length - 1; i++) {
            int max = i;
            for (int j = i + 1; j < vetor.length; j++) {
                if (vetor[j] > vetor[max]) max = j;  
            }
            int temp = vetor[i];
            vetor[i] = vetor[max];
            vetor[max] = temp;
        } 
    }

    void visualizar(double[] numeros) {
        for (double num : numeros) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    void visualizar(int[] numeros) {
        for (int num : numeros) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
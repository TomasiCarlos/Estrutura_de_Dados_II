import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int[] vetor = {20, 5, 55, 60, 26, 9};
        selectionSort(vetor);
    }

    public static void selectionSort(int[] vetor) {
        for (int ind = 0; ind < vetor.length - 1; ind++) {
            int menInd = ind;

            for (int indiceAux = ind + 1; indiceAux < vetor.length; indiceAux++) {
                if (vetor[indiceAux] < vetor[menInd]) {
                    menInd = indiceAux;
                }
            }

            int auxiliar = vetor[ind];
            vetor[ind] = vetor[menInd];
            vetor[menInd] = auxiliar;
        }

        System.out.println(Arrays.toString(vetor));
    }
}



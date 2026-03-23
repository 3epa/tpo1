package ru.itmo.se;


public class HeapSort {

    public void sort(int[] array) {
        if (array == null || array.length <= 1) {
            return;
        }

        int n = array.length;

        buildMaxHeap(array);

        for (int i = n - 1; i > 0; i--) {
            swap(array, 0, i);
            siftDown(array, 0, i);
        }
    }

    public void buildMaxHeap(int[] array) {
        int n = array.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            siftDown(array, i, n);
        }
    }

    public void siftDown(int[] array, int i, int n) {
        while (2 * i + 1 < n) {
            int leftChild = 2 * i + 1;
            int rightChild = 2 * i + 2;
            int largest = i;

            if (array[leftChild] > array[largest]) {
                largest = leftChild;
            }

            if (rightChild < n && array[rightChild] > array[largest]) {
                largest = rightChild;
            }

            if (largest != i) {
                swap(array, i, largest);
                i = largest;
            } else {
                break;
            }
        }
    }

    private void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}

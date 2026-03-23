package ru.itmo.se;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class HeapSortTest {
    private HeapSort heapSort;

    @BeforeEach
    public void setUp() {
        heapSort = new HeapSort();
    }

    @Test
    @DisplayName("siftDown выбирает левого потомка")
    public void testSiftDownLeftChild() {
        int[] array = {10, 20, 5};

        heapSort.siftDown(array, 0, array.length);

        assertArrayEquals(new int[]{20, 10, 5}, array);
    }

    @Test
    @DisplayName("siftDown выбирает правого потомка")
    public void testSiftDownRightChild() {
        int[] array = {10, 20, 30};

        heapSort.siftDown(array, 0, array.length);

        assertArrayEquals(new int[]{30, 20, 10}, array);
    }

    @Test
    @DisplayName("siftDown выбирает родителя, ничего не меняя")
    public void testSiftDownParent() {
        int[] array = {50, 20, 30};

        heapSort.siftDown(array, 0, array.length);

        assertArrayEquals(new int[]{50, 20, 30}, array);
    }

    @Test
    @DisplayName("siftDown выбирает для листа ничего не меняет")
    public void testSiftDownLeaf() {
        int[] array = {10, 5, 2};
        heapSort.siftDown(array, 1, array.length);
        assertArrayEquals(new int[]{10, 5, 2}, array);
    }

    @Test
    @DisplayName("siftDown спускает первый элемент вниз на несколько уровней")
    public void testSiftDownMultipleLevels() {
        // Дерево до:
        //       10
        //    /      \
        //   40      30
        //  /  \    /
        // 20  15  5
        int[] array = {10, 40, 30, 20, 15, 5};

        heapSort.siftDown(array, 0, array.length);

        // Дерево после:
        //       40
        //    /      \
        //   20      30
        //  /  \    /
        // 10  15  5
        assertArrayEquals(new int[]{40, 20, 30, 10, 15, 5}, array);
    }

    @Test
    @DisplayName("buildMaxHeap строит кучу из входного массива")
    public void testBuildMaxHeap() {
        // Дерево до:
        //       3
        //    /     \
        //   1        4
        //  /  \    /
        // 1    5   9
        int[] array = {3, 1, 4, 1, 5, 9};

        heapSort.buildMaxHeap(array);

        // Дерево после:
        //       9
        //    /     \
        //   5        4
        //  /  \    /
        // 1    1   3
        assertArrayEquals(new int[]{9, 5, 4, 1, 1, 3}, array);
    }

    @Test
    @DisplayName("Сортировка случайного массива")
    public void testHeapSortTypical() {
        int[] array = {12, 11, 13, 5, 6, 7};

        heapSort.sort(array);

        assertArrayEquals(new int[]{5, 6, 7, 11, 12, 13}, array);
    }

    @Test
    @DisplayName("Сортировка уже отсортированного массива")
    public void testHeapSortAlreadySorted() {
        int[] array = {1, 2, 3, 4, 5, 6};
        heapSort.sort(array);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6}, array);
    }

    @Test
    @DisplayName("Сортировка обратно отсортированного массива")
    public void testHeapSortReverseSorted() {
        int[] array = {6, 5, 4, 3, 2, 1};
        heapSort.sort(array);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6}, array);
    }

    @Test
    @DisplayName("Сортировка массива с дупликатами")
    public void testHeapSortWithDuplicates() {
        int[] array = {4, 2, 4, 2, 4, 1};
        heapSort.sort(array);
        assertArrayEquals(new int[]{1, 2, 2, 4, 4, 4}, array);
    }

    @Test
    @DisplayName("Сортировка массива с одним элементом")
    public void testHeapSortSingleElement() {
        int[] array = {42};
        heapSort.sort(array);
        assertArrayEquals(new int[]{42}, array);
    }

    @Test
    @DisplayName("Сортировка массива с двуми элементами")
    public void testHeapSortTwoElements() {
        int[] array = {52, 42};
        heapSort.sort(array);
        assertArrayEquals(new int[]{42, 52}, array);
    }

    @Test
    @DisplayName("Граничный случай: сортировка пустого массива")
    public void testHeapSortEmpty() {
        int[] emptyArray = {};
        assertDoesNotThrow(() -> heapSort.sort(emptyArray));
        assertArrayEquals(new int[]{}, emptyArray);
    }

    @Test
    @DisplayName("Граничный случай: сортировка null массива")
    public void testHeapSortNull() {
        assertDoesNotThrow(() -> heapSort.sort(null));
    }

}

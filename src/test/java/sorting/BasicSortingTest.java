package sorting;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Arrays;

/**
 * Unit tests for the BasicSorting class.
 */
public class BasicSortingTest {

    /**
     * Tests the bubbleSort method with various input cases.
     */
    @Test
    public void testBubbleSort() {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        int[] expected = {11, 12, 22, 25, 34, 64, 90};

        BasicSorting.bubbleSort(arr);
        assertArrayEquals(expected, arr);

        int[] singleElement = {1};
        int[] singleElementExpected = {1};

        BasicSorting.bubbleSort(singleElement);
        assertArrayEquals(singleElementExpected, singleElement);

        int[] emptyArray = {};
        int[] emptyExpected = {};

        BasicSorting.bubbleSort(emptyArray);
        assertArrayEquals(emptyExpected, emptyArray);
    }

    /**
     * Tests the selectionSort method with various input cases.
     */
    @Test
    public void testSelectionSort() {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        int[] expected = {11, 12, 22, 25, 34, 64, 90};

        BasicSorting.selectionSort(arr);
        assertArrayEquals(expected, arr);

        int[] singleElement = {1};
        int[] singleElementExpected = {1};

        BasicSorting.selectionSort(singleElement);
        assertArrayEquals(singleElementExpected, singleElement);

        int[] emptyArray = {};
        int[] emptyExpected = {};

        BasicSorting.selectionSort(emptyArray);
        assertArrayEquals(emptyExpected, emptyArray);
    }

    /**
     * Tests the insertionSort method with various input cases.
     */
    @Test
    public void testInsertionSort() {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        int[] expected = {11, 12, 22, 25, 34, 64, 90};

        BasicSorting.insertionSort(arr);
        assertArrayEquals(expected, arr);

        int[] singleElement = {1};
        int[] singleElementExpected = {1};

        BasicSorting.insertionSort(singleElement);
        assertArrayEquals(singleElementExpected, singleElement);

        int[] emptyArray = {};
        int[] emptyExpected = {};

        BasicSorting.insertionSort(emptyArray);
        assertArrayEquals(emptyExpected, emptyArray);
    }

    /**
     * Tests the shellSort method with various input cases.
     */
    @Test
    public void testShellSort() {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        int[] expected = {11, 12, 22, 25, 34, 64, 90};

        BasicSorting.shellSort(arr);
        assertArrayEquals(expected, arr);

        int[] singleElement = {1};
        int[] singleElementExpected = {1};

        BasicSorting.shellSort(singleElement);
        assertArrayEquals(singleElementExpected, singleElement);

        int[] emptyArray = {};
        int[] emptyExpected = {};

        BasicSorting.shellSort(emptyArray);
        assertArrayEquals(emptyExpected, emptyArray);
    }

    /**
     * Utility test for already sorted arrays.
     */
    @Test
    public void testAlreadySorted() {
        int[] sortedArray = {1, 2, 3, 4, 5, 6, 7};
        int[] expected = {1, 2, 3, 4, 5, 6, 7};

        int[] bubbleSortArray = Arrays.copyOf(sortedArray, sortedArray.length);
        BasicSorting.bubbleSort(bubbleSortArray);
        assertArrayEquals(expected, bubbleSortArray);

        int[] selectionSortArray = Arrays.copyOf(sortedArray, sortedArray.length);
        BasicSorting.selectionSort(selectionSortArray);
        assertArrayEquals(expected, selectionSortArray);

        int[] insertionSortArray = Arrays.copyOf(sortedArray, sortedArray.length);
        BasicSorting.insertionSort(insertionSortArray);
        assertArrayEquals(expected, insertionSortArray);

        int[] shellSortArray = Arrays.copyOf(sortedArray, sortedArray.length);
        BasicSorting.shellSort(shellSortArray);
        assertArrayEquals(expected, shellSortArray);
    }

    @Test
    public void testReverseSortedArrays() {
        int[] reverseSorted = {7, 6, 5, 4, 3, 2, 1};
        int[] expected = {1, 2, 3, 4, 5, 6, 7};

        int[] bubbleSortArray = Arrays.copyOf(reverseSorted, reverseSorted.length);
        BasicSorting.bubbleSort(bubbleSortArray);
        assertArrayEquals(expected, bubbleSortArray);

        int[] selectionSortArray = Arrays.copyOf(reverseSorted, reverseSorted.length);
        BasicSorting.selectionSort(selectionSortArray);
        assertArrayEquals(expected, selectionSortArray);

        int[] insertionSortArray = Arrays.copyOf(reverseSorted, reverseSorted.length);
        BasicSorting.insertionSort(insertionSortArray);
        assertArrayEquals(expected, insertionSortArray);

        int[] shellSortArray = Arrays.copyOf(reverseSorted, reverseSorted.length);
        BasicSorting.shellSort(shellSortArray);
        assertArrayEquals(expected, shellSortArray);
    }

    @Test
    public void testAlmostSortedArrays() {
        int[] almostSorted = {1, 2, 4, 3, 5, 7, 6};
        int[] expected = {1, 2, 3, 4, 5, 6, 7};

        int[] bubbleSortArray = Arrays.copyOf(almostSorted, almostSorted.length);
        BasicSorting.bubbleSort(bubbleSortArray);
        assertArrayEquals(expected, bubbleSortArray);

        int[] selectionSortArray = Arrays.copyOf(almostSorted, almostSorted.length);
        BasicSorting.selectionSort(selectionSortArray);
        assertArrayEquals(expected, selectionSortArray);

        int[] insertionSortArray = Arrays.copyOf(almostSorted, almostSorted.length);
        BasicSorting.insertionSort(insertionSortArray);
        assertArrayEquals(expected, insertionSortArray);

        int[] shellSortArray = Arrays.copyOf(almostSorted, almostSorted.length);
        BasicSorting.shellSort(shellSortArray);
        assertArrayEquals(expected, shellSortArray);
    }

    @Test
    public void testTwoAndThreeElementArrays() {
        int[] twoElements = {2, 1};
        int[] twoElementsExpected = {1, 2};
        int[] threeElements = {3, 1, 2};
        int[] threeElementsExpected = {1, 2, 3};

        int[] bubbleSortTwo = Arrays.copyOf(twoElements, twoElements.length);
        BasicSorting.bubbleSort(bubbleSortTwo);
        assertArrayEquals(twoElementsExpected, bubbleSortTwo);

        int[] selectionSortTwo = Arrays.copyOf(twoElements, twoElements.length);
        BasicSorting.selectionSort(selectionSortTwo);
        assertArrayEquals(twoElementsExpected, selectionSortTwo);

        int[] insertionSortTwo = Arrays.copyOf(twoElements, twoElements.length);
        BasicSorting.insertionSort(insertionSortTwo);
        assertArrayEquals(twoElementsExpected, insertionSortTwo);

        int[] shellSortTwo = Arrays.copyOf(twoElements, twoElements.length);
        BasicSorting.shellSort(shellSortTwo);
        assertArrayEquals(twoElementsExpected, shellSortTwo);

        int[] bubbleSortThree = Arrays.copyOf(threeElements, threeElements.length);
        BasicSorting.bubbleSort(bubbleSortThree);
        assertArrayEquals(threeElementsExpected, bubbleSortThree);

        int[] selectionSortThree = Arrays.copyOf(threeElements, threeElements.length);
        BasicSorting.selectionSort(selectionSortThree);
        assertArrayEquals(threeElementsExpected, selectionSortThree);

        int[] insertionSortThree = Arrays.copyOf(threeElements, threeElements.length);
        BasicSorting.insertionSort(insertionSortThree);
        assertArrayEquals(threeElementsExpected, insertionSortThree);

        int[] shellSortThree = Arrays.copyOf(threeElements, threeElements.length);
        BasicSorting.shellSort(shellSortThree);
        assertArrayEquals(threeElementsExpected, shellSortThree);
    }

    @Test
    public void testDuplicatesAndNegativeValues() {
        int[] values = {4, -2, 4, 0, -2, 1, 4};
        int[] expected = {-2, -2, 0, 1, 4, 4, 4};

        int[] bubbleSortArray = Arrays.copyOf(values, values.length);
        BasicSorting.bubbleSort(bubbleSortArray);
        assertArrayEquals(expected, bubbleSortArray);

        int[] selectionSortArray = Arrays.copyOf(values, values.length);
        BasicSorting.selectionSort(selectionSortArray);
        assertArrayEquals(expected, selectionSortArray);

        int[] insertionSortArray = Arrays.copyOf(values, values.length);
        BasicSorting.insertionSort(insertionSortArray);
        assertArrayEquals(expected, insertionSortArray);

        int[] shellSortArray = Arrays.copyOf(values, values.length);
        BasicSorting.shellSort(shellSortArray);
        assertArrayEquals(expected, shellSortArray);
    }
}

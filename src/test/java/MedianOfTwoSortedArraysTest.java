import java.util.Arrays;
import java.util.Random;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MedianOfTwoSortedArraysTest {
    private final MedianOfTwoSortedArrays solution = new MedianOfTwoSortedArrays();

    @Test
    void examples() {
        assertEquals(2.0, solution.findMedianSortedArrays(new int[] { 1, 3 }, new int[] { 2 }));
        assertEquals(2.5, solution.findMedianSortedArrays(new int[] { 1, 2 }, new int[] { 3, 4 }));
    }

    @Test
    void handlesEmptySidesNegativeValuesAndDuplicateBoundaries() {
        assertEquals(-3.5, solution.findMedianSortedArrays(new int[0], new int[] { -5, -2 }));
        assertEquals(7.0, solution.findMedianSortedArrays(new int[] { 7 }, new int[0]));
        assertEquals(2.0, solution.findMedianSortedArrays(new int[] { 2, 2 }, new int[] { 1, 2, 2, 3 }));
    }

    @Test
    void matchesSortingBothArraysTogether() {
        Random random = new Random(4);
        for (int i = 0; i < 200; i++) {
            int size = random.nextInt(1, 15);
            int split = random.nextInt(size + 1);
            int[] a = random.ints(split, -10, 11).sorted().toArray();
            int[] b = random.ints(size - split, -10, 11).sorted().toArray();
            int[] sorted = IntStream.concat(Arrays.stream(a), Arrays.stream(b)).sorted().toArray();
            double expected = (sorted[(size - 1) / 2] + sorted[size / 2]) / 2.0;
            assertEquals(expected, solution.findMedianSortedArrays(a, b),
                    Arrays.toString(a) + " and " + Arrays.toString(b));
        }
    }
}

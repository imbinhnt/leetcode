import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TwoSumTest {
    @Test
    void examples() {
        check(new int[] { 2, 7, 11, 15 }, 9);
        check(new int[] { 3, 2, 4 }, 6);
        check(new int[] { 3, 3 }, 6);
    }

    @Test
    void edgeCases() {
        check(new int[] { -8, -3, -5, -2 }, -11);
        check(new int[] { 0, 4, 7, 0 }, 0);
        check(new int[] { 1, 5, 5, 7 }, 10);
        check(new int[] { 8, 2, 4, -3 }, 5);
        check(new int[] { -1_000_000_000, 1_000_000_000, 2, -1 }, 999_999_999);
    }

    @Test
    void matchesBruteForceOnUniquePairs() {
        Random random = new Random(1);
        for (int checked = 0; checked < 200; ) {
            int[] nums = random.ints(random.nextInt(2, 13), -10, 11).toArray();
            int first = random.nextInt(nums.length - 1);
            int second = random.nextInt(first + 1, nums.length);
            int target = nums[first] + nums[second];
            int[] expected = uniquePair(nums, target);
            if (expected == null) {
                continue;
            }
            int[] actual = check(nums, target);
            Arrays.sort(actual);
            assertArrayEquals(expected, actual, Arrays.toString(nums) + ", target=" + target);
            checked++;
        }
    }

    private static int[] uniquePair(int[] nums, int target) {
        int[] pair = null;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    if (pair != null) {
                        return null;
                    }
                    pair = new int[] { i, j };
                }
            }
        }
        return pair;
    }

    private static int[] check(int[] nums, int target) {
        String input = Arrays.toString(nums) + ", target=" + target;
        int[] indices = TwoSum.twoSum(nums.clone(), target);
        assertEquals(2, indices.length, input);
        for (int index : indices) {
            assertTrue(index >= 0 && index < nums.length, input);
        }
        assertNotEquals(indices[0], indices[1], input);
        assertEquals(target, nums[indices[0]] + nums[indices[1]], input);
        return indices;
    }
}

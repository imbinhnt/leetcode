import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class AddTwoNumbersTest {
    @Test
    void examples() {
        assertSum("342", "465", "807");
        assertSum("0", "0", "0");
        assertSum("9999999", "9999", "10009998");
    }

    @Test
    void handlesUnequalLengthsAndCarryThroughEveryDigit() {
        assertSum("0", "5002", "5002");
        assertSum("1", "9".repeat(100), "1" + "0".repeat(100));
    }

    @Test
    void matchesIntegerAddition() {
        Random random = new Random(2);
        for (int i = 0; i < 200; i++) {
            int a = random.nextInt(10_000);
            int b = random.nextInt(10_000);
            assertSum(Integer.toString(a), Integer.toString(b), Integer.toString(a + b));
        }
    }

    private static ListNode reversedDigits(String number) {
        ListNode head = null;
        for (char digit : number.toCharArray()) {
            head = new ListNode(digit - '0', head);
        }
        return head;
    }

    private static void assertSum(String a, String b, String expected) {
        ListNode node = new AddTwoNumbers().addTwoNumbers(reversedDigits(a), reversedDigits(b));
        String input = a + " + " + b;
        for (int i = expected.length() - 1; i >= 0; i--) {
            assertNotNull(node, input);
            assertEquals(expected.charAt(i) - '0', node.value, input);
            node = node.next;
        }
        assertNull(node, input);
    }
}

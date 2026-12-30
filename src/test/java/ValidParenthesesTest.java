import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ValidParenthesesTest {
    private final ValidParentheses solution = new ValidParentheses();

    @Test
    void examples() {
        check("()", true);
        check("()[]{}", true);
        check("(]", false);
        check("([])", true);
        check("([)]", false);
    }

    @Test
    void edgeCases() {
        check("(", false);
        check(")(", false);
        check("((", false);
        check("{[()()]}", true);
    }

    @Test
    void randomInputsMatchReference() {
        Random random = new Random(20);
        String brackets = "()[]{}";
        for (int i = 0; i < 200; i++) {
            StringBuilder input = new StringBuilder();
            int length = 1 + random.nextInt(20);
            while (input.length() < length) {
                input.append(brackets.charAt(random.nextInt(brackets.length())));
            }
            String s = input.toString();
            check(s, reducesToEmpty(s));
        }
    }

    private boolean reducesToEmpty(String s) {
        int previousLength;
        do {
            previousLength = s.length();
            s = s.replace("()", "").replace("[]", "").replace("{}", "");
        } while (s.length() < previousLength);
        return s.isEmpty();
    }

    private void check(String input, boolean expected) {
        assertEquals(expected, solution.isValid(input), "input: '" + input + "'");
    }
}

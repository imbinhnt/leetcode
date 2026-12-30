import java.util.HashSet;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class LongestSubstringWithoutRepeatingCharactersTest {
    private final LongestSubstringWithoutRepeatingCharacters solution =
            new LongestSubstringWithoutRepeatingCharacters();

    @Test
    void examples() {
        check("abcabcbb", 3);
        check("bbbbb", 1);
        check("pwwkew", 3);
    }

    @Test
    void edgeCases() {
        check("abba", 2);
        check("", 0);
        check("a 1!a", 4);
    }

    @Test
    void randomInputsMatchReference() {
        Random random = new Random(3);
        String alphabet = "abcABC 01!#";
        for (int i = 0; i < 200; i++) {
            StringBuilder input = new StringBuilder();
            int length = random.nextInt(31);
            while (input.length() < length) {
                input.append(alphabet.charAt(random.nextInt(alphabet.length())));
            }
            String s = input.toString();
            check(s, longestUniqueLength(s));
        }
    }

    private int longestUniqueLength(String s) {
        int best = 0;
        for (int start = 0; start < s.length(); start++) {
            HashSet<Character> seen = new HashSet<>();
            for (int end = start; end < s.length(); end++) {
                if (!seen.add(s.charAt(end))) {
                    break;
                }
            }
            best = Math.max(best, seen.size());
        }
        return best;
    }

    private void check(String input, int expected) {
        assertEquals(expected, solution.lengthOfLongestSubstring(input), "input: '" + input + "'");
    }
}

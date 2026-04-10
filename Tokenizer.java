import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Tokenizer class for 'Token by Antigravity' project.
 * This class provides basic tokenization functionality.
 */
public class Tokenizer {

    /**
     * Tokenizes the input string into a list of strings based on whitespace and punctuation.
     * @param input The string to tokenize.
     * @return A list of tokens.
     */
    public List<String> tokenize(String input) {
        if (input == null || input.isEmpty()) {
            return new ArrayList<>();
        }

        List<String> tokens = new ArrayList<>();
        // Simple regex to match words and symbols
        Pattern pattern = Pattern.compile("\\w+|[^\\w\\s]");
        Matcher matcher = pattern.matcher(input);

        while (matcher.find()) {
            tokens.add(matcher.group());
        }

        return tokens;
    }

    /**
     * Main method for testing the Tokenizer.
     */
    public static void main(String[] args) {
        Tokenizer tokenizer = new Tokenizer();
        String testInput = "Hello, world! This is a test for Antigravity.";
        List<String> tokens = tokenizer.tokenize(testInput);

        System.out.println("Input: " + testInput);
        System.out.println("Tokens: " + tokens);
        System.out.println("Token Count: " + tokens.size());
    }
}

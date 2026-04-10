import java.util.List;
import java.io.FileWriter;
import java.io.IOException;

/**
 * PromptTester class for 'Token by Antigravity' project.
 * This class defines and tests the 5 most important prompts.
 */
public class PromptTester {

    public static void main(String[] args) {
        Tokenizer tokenizer = new Tokenizer();

        String[] importantPrompts = {
            "Explain this code in detail.",
            "Refactor this function to be more efficient.",
            "Find potential bugs in this snippet.",
            "Write unit tests for this class.",
            "Implement a new feature based on this description."
        };

        System.out.println("========================================");
        System.out.println("   Token by Antigravity - Prompt Test   ");
        System.out.println("========================================\n");

        StringBuilder report = new StringBuilder();
        report.append("Prompts and Token Counts:\n");

        for (int i = 0; i < importantPrompts.length; i++) {
            String prompt = importantPrompts[i];
            List<String> tokens = tokenizer.tokenize(prompt);
            System.out.println("Prompt " + (i + 1) + ": " + prompt);
            System.out.println("Token Count: " + tokens.size());
            System.out.println("----------------------------------------");

            report.append("Prompt ").append(i + 1).append(": ").append(prompt).append("\n");
            report.append("Token Count: ").append(tokens.size()).append("\n\n");
        }

        // Save prompts to a file for reference
        try (FileWriter writer = new FileWriter("prompts.txt")) {
            writer.write(report.toString());
            System.out.println("\nSuccessfully saved results to prompts.txt");
        } catch (IOException e) {
            System.err.println("Error saving prompts: " + e.getMessage());
        }
    }
}

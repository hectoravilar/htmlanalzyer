import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class HtmlAnalyzer {

    /**
     * Main method that runs the HTML analyzer.
     * Takes a URL as input and prints the deepest nested text.
     *
     * @param args command line arguments, expects a URL
     * @throws IllegalArgumentException if no URL is provided
     * @throws RuntimeException         if HTML content is empty
     */
    public static void main(String[] args) {
        if (args.length == 0) {
            throw new IllegalArgumentException("Please provide a URL");
        }

        String urlAddress = args[0];
        List<String> htmlLines = fetchHtml(urlAddress);

        if (htmlLines.isEmpty()) {
            throw new RuntimeException("HTML content is empty");
        }

        String result = analyzeDeepestText(htmlLines);
        System.out.println(result);
    }

    /**
     * Fetches HTML content from a URL and returns it as a list of lines.
     * Empty lines are skipped.
     *
     * @param urlString the URL to fetch HTML from
     * @return list of non-empty HTML lines
     * @throws IllegalArgumentException if the URL is malformed
     */
    private static List<String> fetchHtml(String urlString) {
        List<String> lines = new ArrayList<>();

        try {
            URL url = new URL(urlString);
            BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream()));
            String line;

            while ((line = reader.readLine()) != null) {
                String trimmedLine = line.trim();

                if (!trimmedLine.isEmpty()) {
                    lines.add(trimmedLine);
                }
            }

            reader.close();
        } catch (IOException e) {
            throw new IllegalArgumentException("Malformatted URL: " + urlString);
        }

        return lines;
    }

    /**
     * Analyzes HTML lines to find the text at the deepest nesting level.
     * Uses a stack to track opening tags and validate proper tag matching.
     *
     * @param htmlLines list of HTML lines to analyze
     * @return the deepest nested text or "malformed HTML" if structure is invalid
     */
    private static String analyzeDeepestText(List<String> htmlLines) {
        int currentDepth = 0;
        int maxDepth = -1;
        String deepestText = "";
        Stack<String> tagStack = new Stack<>();

        for (String line : htmlLines) {
            if (line.startsWith("</")) {
                currentDepth--;

                if (tagStack.isEmpty()) {
                    return "malformed HTML";
                }

                String expectedOpeningTag = tagStack.pop();
                String closingTagContent = line.replace("</", "").replace(">", "");
                String openingTagContent = expectedOpeningTag.replace("<", "").replace(">", "");

                if (!closingTagContent.equals(openingTagContent)) {
                    return "malformed HTML";
                }
            } else if (line.startsWith("<")) {
                currentDepth++;
                tagStack.push(line);
            } else {
                if (currentDepth > maxDepth) {
                    maxDepth = currentDepth;
                    deepestText = line;
                }
            }
        }

        if (!tagStack.isEmpty()) {
            return "malformed HTML";
        }

        return deepestText;
    }
}
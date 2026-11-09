import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class BookSearchRemove {

    // Searches for a book by its title in books.json.
    public static boolean searchBook(String title) throws IOException {
        if (title == null || title.trim().isEmpty()) {
            System.out.println("Please enter a book title.");
            return false;
        }
        String content = Files.readString(Path.of("books.json"));

        String bookTitle = "\"title\": \"" + title.trim() + "\"";

        if (content.contains(bookTitle)) {
            System.out.println("Book found: " + title);
            return true;
        } else {
            System.out.println("Book not found.");
            return false;
        }
    }

    // Removes a book from books.json using its title.
    public static boolean removeBook(String title) throws IOException {
        if (title == null || title.trim().isEmpty()) {
            System.out.println("Please enter a book title.");
            return false;
        }
        String content = Files.readString(Path.of("books.json"));
        String bookTitle = "\"title\": \"" + title.trim() + "\"";

        if (!content.contains(bookTitle)) {
            System.out.println("Book not found.");
            return false;
        }

        String updatedContent = content.replaceAll(
                "(?s)\\{(?:(?!\\{).)*?\"title\"\\s*:\\s*\"" +
                        java.util.regex.Pattern.quote(title) +
                        "\"(?:(?!\\{).)*?\\}\\s*,?",
                ""
        );

        updatedContent = updatedContent.replaceAll("\\[\\s*,", "[");
        updatedContent = updatedContent.replaceAll(",\\s*\\]", "]");
        updatedContent = updatedContent.replaceAll("\\[\\s*\\]", "[]");

        Files.writeString(Path.of("books.json"), updatedContent);

        System.out.println("Book removed successfully.");
        return true;
    }
}
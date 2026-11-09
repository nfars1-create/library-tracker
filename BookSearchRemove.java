import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class BookSearchRemove {

    public static boolean searchBook(String title) throws IOException {

        String content = Files.readString(Path.of("books.json"));

        String bookTitle = "\"title\": \"" + title + "\"";

        if (content.contains(bookTitle)) {
            System.out.println("Book found: " + title);
            return true;
        } else {
            System.out.println("Book not found.");
            return false;
        }
    }
}